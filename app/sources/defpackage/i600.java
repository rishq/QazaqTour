package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class i600 {
    public static final h80 toActivityDifficulty(Integer num) {
        int iIntValue = num != null ? num.intValue() : k600.Strenuous.getFirstValueInRange();
        int i = h600.$EnumSwitchMapping$0[k600.Companion.parseFromRating(iIntValue).ordinal()];
        if (i == 1) {
            return new d80(iIntValue);
        }
        if (i == 2) {
            return new f80(iIntValue);
        }
        if (i == 3) {
            return new e80(iIntValue);
        }
        if (i == 4) {
            return new g80(iIntValue);
        }
        k530.a();
        return null;
    }
}
