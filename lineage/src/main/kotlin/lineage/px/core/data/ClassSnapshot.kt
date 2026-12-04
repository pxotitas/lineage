package lineage.px.core.data

// Progress kept per class, so switching lineage and coming back restores level, XP and tree.
class ClassSnapshot(val level: Int, val xp: Int, val ranks: Map<String, Int>)
