package lineage.px.core.lineage

class ParamStore {
    private val byClass = HashMap<String, ClassParams>()

    operator fun get(classId: String): ClassParams = byClass[classId] ?: ClassParams.EMPTY

    operator fun set(classId: String, params: ClassParams) {
        byClass[classId] = params
    }
}
