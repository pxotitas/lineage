package lineage.px.core.lineage

class ClassRegistry(classes: List<LineageClass>) {
    private val byId = classes.associateBy { it.id }

    val all: Collection<LineageClass> get() = byId.values

    operator fun get(id: String): LineageClass? = byId[id]

    fun ids(): Set<String> = byId.keys

    fun bind(context: ClassContext) = all.forEach { it.context = context }
}
