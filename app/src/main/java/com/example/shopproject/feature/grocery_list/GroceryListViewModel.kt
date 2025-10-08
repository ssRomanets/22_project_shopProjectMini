package com.example.shopproject.feature.grocery_list

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shopproject.data.user_preferences.UserPreferencesRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.launch
import com.example.shopproject.data.category.CategoryRepository
import com.example.shopproject.data.grocery.GroceryRepository
import com.example.shopproject.data.grocery_list.GroceryListRepository
import com.example.shopproject.data.product.ProductRepository
import com.example.shopproject.model.Grocery
import com.example.shopproject.ui.components.grocery_list.GroceryGroup
import com.example.shopproject.ui.helpers.UiEvent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.mapNotNull
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import com.example.shopproject.R
import com.example.shopproject.network.di.Dispatcher
import com.example.shopproject.network.di.GroceryGeniusDispatchers
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlin.text.category
import kotlin.toString

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel(assistedFactory = GroceryListViewModel.Factory::class)
class GroceryListViewModel @AssistedInject constructor(
    @Assisted val openedGroceryListId: String,
    private val groceryRepository: GroceryRepository,
    private val groceryListRepository: GroceryListRepository,
    private val userPreferencesRepository: UserPreferencesRepository,
    private val productRepository: ProductRepository,
    private val categoryRepository: CategoryRepository,
    @Dispatcher(GroceryGeniusDispatchers.Default) private val defaultDispatcher: CoroutineDispatcher
): ViewModel() {
    var openedGroceryListName by mutableStateOf<TextFieldValue?>(null)
        private set

    private val openedGroceryListNameFlow = snapshotFlow { openedGroceryListName?.text }.mapNotNull { it }

    private val _groceryGroupsFlow = MutableStateFlow<List<GroceryGroup>?>(null)
    val groceryGroupsFlow = _groceryGroupsFlow.asStateFlow()

    private val _closeGroceryListScreenEvent = MutableStateFlow<UiEvent<Unit>?>(null)
    val closeGroceryListScreenEvent = _closeGroceryListScreenEvent.asStateFlow()

    private val _groceryListEditModeIsEnabledFlow = MutableStateFlow(false)
    val groceryListEditModeIsEnabledFlow = _groceryListEditModeIsEnabledFlow.asStateFlow()

    val categoriesFlow = categoryRepository.getAllCategories()
        .map{ categories -> categories.sortedBy { it.sortingPriority }}
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    private val openedCategoryIdFlow = MutableStateFlow<String?>(null)
    val openedCategoryFlow = openedCategoryIdFlow
        .flatMapLatest { categoryId ->
            Log.w("AAA@@@", categoryId.toString())
            categoryId?.let { categoryRepository.getCategoryById(it) } ?: flowOf(null)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null,
        )

    private val _openedCategoryGroceriesFlow = MutableStateFlow(emptyList<Grocery>())
    val openedCategoryGroceriesFlow = _openedCategoryGroceriesFlow.asStateFlow()

    private val groceriesInList = groceryRepository.getGroceriesFromList(openedGroceryListId)

    private val categoryProductsFlow = openedCategoryIdFlow.flatMapLatest { categoryId ->
        productRepository.getProductsByCategory(categoryId)
    }

    private val _navigateToCategoryScreenEvent = MutableStateFlow<UiEvent<Unit>?>(null)
    val navigateToCategoryScreenEvent = _navigateToCategoryScreenEvent.asStateFlow()

    private val _groceryListPurchaseStateFlow = MutableStateFlow(GroceryListPurchaseState.LIST_IS_EMPTY)
    val groceryListPurchaseStateFlow = _groceryListPurchaseStateFlow.asStateFlow()

    private val _scrollUpEventFlow = MutableStateFlow<UiEvent<Unit>?>(null)
    val scrollUpEventFlow = _scrollUpEventFlow.asStateFlow()

    init {
        viewModelScope.launch {
            categoryProductsFlow.combine(groceriesInList) { products, groceriesFromList ->
                products.map { product ->
                    val groceryFromList = groceriesFromList.find { it.productId == product.id }
                    Grocery(
                        productId = product.id,
                        name = product.name,
                        purchased = groceryFromList?.purchased ?: true,
                        icon = product.icon,
                        category = product.category,
                        productIsDefault = product.isDefault,
                    )
                }
            }.collectLatest { groceries ->
                _openedCategoryGroceriesFlow.update {
                    groceries
                }
            }
        }


        viewModelScope.launch{
            userPreferencesRepository.updateLastOpenedListId(openedGroceryListId)
            val openedGroceryList = groceryListRepository.getGroceryListById(openedGroceryListId).first()
            if (openedGroceryList != null && openedGroceryList.name.isNotEmpty()) {
                openedGroceryListName = TextFieldValue(openedGroceryList.name)
            } else {
                openedGroceryListName = TextFieldValue("")
                _groceryListEditModeIsEnabledFlow.update { true }
            }

            openedGroceryListNameFlow.debounce(800).collect{ listName ->
                groceryListRepository.updateGroceryListName(
                    listId = openedGroceryListId,
                    name = listName.trim()
                )
            }
        }

        viewModelScope.launch {
            groceriesInList.map { groceries ->
                groceries.sortedWith(compareBy(String.CASE_INSENSITIVE_ORDER) {it.name}).groupBy { it.purchased }.toSortedMap()
            }.onEach { groups ->
                val groceryListPurchaseState = when {
                    groups.isEmpty() -> GroceryListPurchaseState.LIST_IS_EMPTY
                    groups.size == 1 && groups.firstKey() -> GroceryListPurchaseState.SHOPPING_DONE
                    else -> GroceryListPurchaseState.LIST_IS_FULL
                }
                _groceryListPurchaseStateFlow.update { groceryListPurchaseState }
                when (groceryListPurchaseState) {
                    GroceryListPurchaseState.LIST_IS_EMPTY,
                    GroceryListPurchaseState.SHOPPING_DONE -> _scrollUpEventFlow.update {
                        object : UiEvent<Unit> {
                            override val data = Unit
                            override fun onConsumed() { _scrollUpEventFlow.update { null } }
                        }
                    }
                    else -> {}
                }
            }
                .map { groups ->
                    groups.map { group ->
                        val purchased = group.key
                        val titleId = if (purchased) R.string.purchased_groceries_group_title else null
                        val sortedGroceries = if (purchased) {
                            group.value.sortedByDescending { it.purchasedLastModified }
                        } else {
                            group.value.sortedWith(compareBy(nullsLast()) {it.category?.sortingPriority})
                        }
                        GroceryGroup(titleId, sortedGroceries)
                    }
                }
                .flowOn(defaultDispatcher)
                .collectLatest { groceryGroups -> _groceryGroupsFlow.update { groceryGroups } }
        }
    }

    fun onIntent(intent: GroceryListsUiIntent) = when(intent) {
        is GroceryListsUiIntent.OnGroceryItemClick -> toggleItemPurchased(intent.item)

        is GroceryListsUiIntent.UpdateGroceryListName -> openedGroceryListName = intent.name

        is GroceryListsUiIntent.OnDeleteGroceryList -> deleteGroceryList()

        is GroceryListsUiIntent.OnKeyboardHidden -> onKeyboardHidden()

        is GroceryListsUiIntent.OnEditGroceryListToggle -> onEditGroceryListToggle(intent.editModeIsEnabled)

        is GroceryListsUiIntent.OnNavigateToCategoryScreen -> onNavigateToCategoryScreen(intent.categoryId)
    }

    private fun onEditGroceryListToggle(editModeIsEnabled: Boolean) {
        val listName = openedGroceryListName
        if (editModeIsEnabled && listName != null) {
            val nameLength = listName.text.length
            openedGroceryListName = listName.copy(selection = TextRange(nameLength, nameLength))
        }
        _groceryListEditModeIsEnabledFlow.update { editModeIsEnabled }
    }

    fun onCategoryScreenGroceryClick(grocery: Grocery) {
        viewModelScope.launch {
            var groceryIsAlreadyInList: Boolean = false
            if (groceriesInList.first().isNotEmpty())
                groceryIsAlreadyInList = groceriesInList.first().any { it.productId == grocery.productId}

            if (groceryIsAlreadyInList) {
                groceryRepository.updatePurchased(
                    productId = grocery.productId, listId = openedGroceryListId, purchased = !grocery.purchased
                )
            } else {
                groceryRepository.addGroceryToList(
                    productId = grocery.productId, listId = openedGroceryListId,
                    description = grocery.description, purchased = !grocery.purchased
                )
            }
        }
    }

    private fun toggleItemPurchased(item: Grocery) {
        viewModelScope.launch {
            groceryRepository.updatePurchased(productId = item.productId, listId = openedGroceryListId, purchased = !item.purchased)
        }
    }

    private fun onKeyboardHidden() {
        val name = openedGroceryListName?.text
        if (name?.isNotEmpty() == true) {
            openedGroceryListName = TextFieldValue(name.trim())
            _groceryListEditModeIsEnabledFlow.update { false }
        }
    }

    private fun deleteGroceryList() {
        viewModelScope.launch {
            groceryListRepository.deleteGroceryListById(openedGroceryListId)
            _closeGroceryListScreenEvent.update {
                object : UiEvent<Unit> {
                    override val data = Unit
                    override fun onConsumed() {
                        _closeGroceryListScreenEvent.update { null }
                    }
                }
            }
        }
    }

    private fun onNavigateToCategoryScreen(categoryId: String?) {
        viewModelScope.launch {
            openedCategoryIdFlow.update { categoryId}
            _navigateToCategoryScreenEvent.update {
                object : UiEvent<Unit> {
                    override val data = Unit
                    override fun onConsumed() {
                        _navigateToCategoryScreenEvent.update { null }
                    }
                }
            }
        }
    }


    @AssistedFactory
    interface Factory {
        fun create(openGroceryListId: String): GroceryListViewModel
    }
}




