package defpackage;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public enum ej1 {
    MAP_PROFILE_PHOTO("map_profile_photo"),
    TRAIL_PROFILE_PHOTO("trail_profile_photo"),
    PHOTO(a8k.MAP_MARKER_TYPE);

    private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
    private final String apiValue;

    ej1(String str) {
        this.apiValue = str;
    }

    public static wra getEntries() {
        return $ENTRIES;
    }

    public final String getApiValue() {
        return this.apiValue;
    }

    /* JADX INFO: renamed from: toDomain-d1pmJ48, reason: not valid java name */
    public final Object m401toDomaind1pmJ48() {
        try {
            ect ectVar = gct.c;
            int i = dj1.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return p6q.MAP_PROFILE_PHOTO;
            }
            if (i == 2) {
                return p6q.TRAIL_PROFILE_PHOTO;
            }
            if (i == 3) {
                return p6q.PHOTO;
            }
            throw new NoWhenBranchMatchedException();
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }
}
