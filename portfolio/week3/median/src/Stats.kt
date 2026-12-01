fun median(values:List<Float>):Float{
    require(values.size>0) {"List can't be empty"}
    val sortedValues = values.sorted()
    val mid = sortedValues.size/2
        return if(sortedValues.size%2==1){
            sortedValues[mid]
        } else{
            (sortedValues[mid]+sortedValues[mid-1])/2
        }
}