package defpackage;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s0b implements xyg {
    public static final Map i;
    public static final LinkedHashMap j;
    public final Instant a;
    public final ZoneOffset b;
    public final Instant c;
    public final ZoneOffset d;
    public final int e;
    public final l2l f;
    public final List g;
    public final List h;

    static {
        p9q.z(uw.TOTAL);
        Map mapE = sjk.e(new Pair("back_extension", 13), new Pair("badminton", 2), new Pair("barbell_shoulder_press", 70), new Pair("baseball", 4), new Pair("basketball", 5), new Pair("bench_press", 70), new Pair("bench_sit_up", 13), new Pair("biking", 8), new Pair("biking_stationary", 9), new Pair("boot_camp", 10), new Pair("boxing", 11), new Pair("burpee", 13), new Pair("cricket", 14), new Pair("crunch", 13), new Pair("dancing", 16), new Pair("deadlift", 70), new Pair("dumbbell_curl_left_arm", 70), new Pair("dumbbell_curl_right_arm", 70), new Pair("dumbbell_front_raise", 70), new Pair("dumbbell_lateral_raise", 70), new Pair("dumbbell_triceps_extension_left_arm", 70), new Pair("dumbbell_triceps_extension_right_arm", 70), new Pair("dumbbell_triceps_extension_two_arm", 70), new Pair("elliptical", 25), new Pair("exercise_class", 26), new Pair("fencing", 27), new Pair("football_american", 28), new Pair("football_australian", 29), new Pair("forward_twist", 13), new Pair("frisbee_disc", 31), new Pair("golf", 32), new Pair("guided_breathing", 33), new Pair("gymnastics", 34), new Pair("handball", 35), new Pair("hiking", 37), new Pair("ice_hockey", 38), new Pair("ice_skating", 39), new Pair("jumping_jack", 36), new Pair("jump_rope", 36), new Pair("lat_pull_down", 70), new Pair("lunge", 13), new Pair("martial_arts", 44), new Pair("paddling", 46), new Pair("para_gliding", 47), new Pair("pilates", 48), new Pair("plank", 13), new Pair("racquetball", 50), new Pair("rock_climbing", 51), new Pair("roller_hockey", 52), new Pair("rowing", 53), new Pair("rowing_machine", 54), new Pair("rugby", 55), new Pair("running", 56), new Pair("running_treadmill", 57), new Pair("sailing", 58), new Pair("scuba_diving", 59), new Pair("skating", 60), new Pair("skiing", 61), new Pair("snowboarding", 62), new Pair("snowshoeing", 63), new Pair("soccer", 64), new Pair("softball", 65), new Pair("squash", 66), new Pair("squat", 13), new Pair("stair_climbing", 68), new Pair("stair_climbing_machine", 69), new Pair("stretching", 71), new Pair("surfing", 72), new Pair("swimming_open_water", 73), new Pair("swimming_pool", 74), new Pair("table_tennis", 75), new Pair("tennis", 76), new Pair("upper_twist", 13), new Pair("volleyball", 78), new Pair("walking", 79), new Pair("water_polo", 80), new Pair("weightlifting", 81), new Pair("wheelchair", 82), new Pair("workout", 0), new Pair("yoga", 83), new Pair("calisthenics", 13), new Pair("high_intensity_interval_training", 36), new Pair("strength_training", 70));
        i = mapE;
        Set<Map.Entry> setEntrySet = mapE.entrySet();
        int iA = rjk.a(jz4.q(10, setEntrySet));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(Integer.valueOf(((Number) entry.getValue()).intValue()), (String) entry.getKey());
        }
        j = linkedHashMap;
    }

    public s0b(Instant instant, ZoneOffset zoneOffset, Instant instant2, ZoneOffset zoneOffset2, int i2) {
        l2l l2lVar = l2l.d;
        y9a y9aVar = y9a.b;
        instant.getClass();
        instant2.getClass();
        l2lVar.getClass();
        y9aVar.getClass();
        y9aVar.getClass();
        this.a = instant;
        this.b = zoneOffset;
        this.c = instant2;
        this.d = zoneOffset2;
        this.e = i2;
        this.f = l2lVar;
        this.g = y9aVar;
        this.h = y9aVar;
        if (instant.isBefore(instant2)) {
            return;
        }
        k530.l("startTime must be before endTime.");
        throw null;
    }

    @Override // defpackage.r6s
    public final l2l a() {
        return this.f;
    }

    @Override // defpackage.xyg
    public final ZoneOffset b() {
        return this.b;
    }

    @Override // defpackage.xyg
    public final Instant c() {
        return this.a;
    }

    @Override // defpackage.xyg
    public final Instant d() {
        return this.c;
    }

    @Override // defpackage.xyg
    public final ZoneOffset e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0b)) {
            return false;
        }
        s0b s0bVar = (s0b) obj;
        return this.e == s0bVar.e && Intrinsics.f(this.a, s0bVar.a) && Intrinsics.f(this.b, s0bVar.b) && Intrinsics.f(this.c, s0bVar.c) && Intrinsics.f(this.d, s0bVar.d) && this.f.equals(s0bVar.f) && this.g.equals(s0bVar.g) && this.h.equals(s0bVar.h);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.e) * 29791;
        ZoneOffset zoneOffset = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (zoneOffset != null ? zoneOffset.hashCode() : 0)) * 31)) * 31;
        ZoneOffset zoneOffset2 = this.d;
        return this.f.hashCode() + ((iHashCode2 + (zoneOffset2 != null ? zoneOffset2.hashCode() : 0)) * 31);
    }
}
