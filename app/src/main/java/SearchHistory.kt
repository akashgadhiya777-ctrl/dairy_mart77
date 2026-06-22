import android.content.Context
import com.example.dairy_mart77.RecentSearchActivty

object SearchHistory {
    private val searchHistoryList=mutableListOf<String>()

    fun addSearch(text: String){
        if (text.isNotEmpty()&&! searchHistoryList.contains(text)){
            searchHistoryList.add(0,text)
        }
    }
    fun getSearchList(): MutableList<String>{
        return searchHistoryList
    }

    fun clearHistory(activty: RecentSearchActivty) {
        searchHistoryList.clear()
    }
    fun loadHistory(context: Context){
        val sp=context.getSharedPreferences("Search", Context.MODE_PRIVATE)
     val data=sp.getString("history","")?:""

      searchHistoryList.clear()
        if (data.isNotEmpty()){
            searchHistoryList.addAll(data.split(","))
        }

    }
    private fun saveHistory(context: Context){
        val sp=context.getSharedPreferences("Search", Context.MODE_PRIVATE)

        sp.edit()
            .putString("history",searchHistoryList.joinToString(","))
            .apply()
    }
}