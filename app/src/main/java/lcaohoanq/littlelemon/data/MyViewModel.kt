package lcaohoanq.littlelemon.data

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.serialization.InternalSerializationApi
import lcaohoanq.littlelemon.utils.fetchMenu
import lcaohoanq.littlelemon.utils.saveMenuToDatabase

class MyViewModel(application: Application) : AndroidViewModel(application) {

    val dataSource =
        "https://raw.githubusercontent.com/Meta-Mobile-Developer-PC/Working-With-Data-API/main/menu.json"

    private val database: AppDatabase = Room.databaseBuilder(
        application,
        AppDatabase::class.java,
        "database"
    ).build()

    fun getAllDatabaseMenuItems(): LiveData<List<MenuItemRoom>> {
        return database.menuItemDao().getAll()
    }

    @OptIn(InternalSerializationApi::class)
    fun fetchMenuDataIfNeeded() {
        viewModelScope.launch(Dispatchers.IO) {
            if (database.menuItemDao().isEmpty()) {
                saveMenuToDatabase(database, fetchMenu(dataSource))
            }
        }
    }
}
