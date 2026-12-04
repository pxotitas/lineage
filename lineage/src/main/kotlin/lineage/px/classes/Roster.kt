package lineage.px.classes

import lineage.px.classes.training.TrainingClass
import lineage.px.core.lineage.LineageClass

// Every playable lineage. Adding a class means adding it here plus classes/<id>.yml and its lang keys.
object Roster {
    fun create(): List<LineageClass> = listOf(
        TrainingClass(),
    )
}
