package lineage.px.classes

import lineage.px.classes.beastmaster.BeastmasterClass
import lineage.px.classes.c_moon.CMoonClass
import lineage.px.classes.crazy_diamond.CrazyDiamondClass
import lineage.px.classes.d4c.D4cClass
import lineage.px.classes.diego_brando_au.DiegoAuClass
import lineage.px.classes.dinosaur.DinosaurClass
import lineage.px.classes.druid.DruidClass
import lineage.px.classes.apiarist.ApiaristClass
import lineage.px.classes.jungle_shaman.JungleShamanClass
import lineage.px.classes.sporeling.SporelingClass
import lineage.px.classes.frostborn.FrostbornClass
import lineage.px.classes.iceologer.IceologerClass
import lineage.px.classes.mariner.MarinerClass
import lineage.px.classes.stormcaller.StormcallerClass
import lineage.px.classes.infernal_smith.InfernalSmithClass
import lineage.px.classes.magmaborn.MagmabornClass
import lineage.px.classes.warped_seer.WarpedSeerClass
import lineage.px.classes.necromancer.NecromancerClass
import lineage.px.classes.deepdelver.DeepdelverClass
import lineage.px.classes.sculk_warden.SculkWardenClass
import lineage.px.classes.pale_watcher.PaleWatcherClass
import lineage.px.classes.arachno.ArachnoClass
import lineage.px.classes.bog_witch.BogWitchClass
import lineage.px.classes.bard.BardClass
import lineage.px.classes.herobrine.HerobrineClass
import lineage.px.classes.nomad.NomadClass
import lineage.px.classes.echoes.EchoesClass
import lineage.px.classes.gold_experience.GoldExperienceClass
import lineage.px.classes.gold_experience_requiem.GoldExperienceRequiemClass
import lineage.px.classes.weather_report.WeatherReportClass
import lineage.px.classes.catch_the_rainbow.CatchTheRainbowClass
import lineage.px.classes.gyro.GyroClass
import lineage.px.classes.gunslinger.GunslingerClass
import lineage.px.classes.hamon.HamonClass
import lineage.px.classes.killer_queen.KillerQueenClass
import lineage.px.classes.king_crimson.KingCrimsonClass
import lineage.px.classes.made_in_heaven.MadeInHeavenClass
import lineage.px.classes.magicians_red.MagiciansRedClass
import lineage.px.classes.november_rain.NovemberRainClass
import lineage.px.classes.purple_haze.PurpleHazeClass
import lineage.px.classes.ranger.RangerClass
import lineage.px.classes.ringo.RingoClass
import lineage.px.classes.samurai.SamuraiClass
import lineage.px.classes.soft_and_wet.SoftAndWetClass
import lineage.px.classes.stone_free.StoneFreeClass
import lineage.px.classes.the_hand.TheHandClass
import lineage.px.classes.spin.SpinClass
import lineage.px.classes.star_platinum.StarPlatinumClass
import lineage.px.classes.stone_mask.StoneMaskClass
import lineage.px.classes.training.TrainingClass
import lineage.px.classes.world.WorldClass
import lineage.px.core.lineage.LineageClass

// Every playable lineage. Adding a class means adding it here plus classes/<id>.yml and its lang keys.
object Roster {
    fun create(): List<LineageClass> = listOf(
        TrainingClass(),
        WorldClass(),
        StarPlatinumClass(),
        KingCrimsonClass(),
        KillerQueenClass(),
        GyroClass(),
        SpinClass(),
        DiegoAuClass(),
        DinosaurClass(),
        CrazyDiamondClass(),
        D4cClass(),
        StoneMaskClass(),
        CMoonClass(),
        MadeInHeavenClass(),
        GoldExperienceClass(),
        GoldExperienceRequiemClass(),
        WeatherReportClass(),
        CatchTheRainbowClass(),
        HamonClass(),
        MagiciansRedClass(),
        EchoesClass(),
        NovemberRainClass(),
        PurpleHazeClass(),
        RingoClass(),
        SoftAndWetClass(),
        StoneFreeClass(),
        TheHandClass(),
        SamuraiClass(),
        RangerClass(),
        GunslingerClass(),
        BeastmasterClass(),
        DruidClass(),
        ApiaristClass(),
        JungleShamanClass(),
        SporelingClass(),
        FrostbornClass(),
        IceologerClass(),
        MarinerClass(),
        StormcallerClass(),
        InfernalSmithClass(),
        MagmabornClass(),
        WarpedSeerClass(),
        NecromancerClass(),
        DeepdelverClass(),
        SculkWardenClass(),
        PaleWatcherClass(),
        ArachnoClass(),
        BogWitchClass(),
        NomadClass(),
        BardClass(),
        HerobrineClass(),
    )
}
