package lineage.px.effect;

import lineage.px.content.EffectDef;

public record Applied(EffectDef effect, int rank) {
    public double value() {
        return effect.perRank() * rank;
    }
}
