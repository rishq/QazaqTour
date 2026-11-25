package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 sf9[], still in use, count: 1, list:
  (r0v1 sf9[]) from 0x005f: CONSTRUCTOR (r0v1 sf9[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:96) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sf9 {
    Easy(dx8.j, qz8.d, R.drawable.ic_denali_difficulty_easy, R.color.color_difficulty_easy),
    Moderate(dx8.l, sz8.d, R.drawable.ic_denali_difficulty_moderate, R.color.color_difficulty_moderate),
    Hard(dx8.k, rz8.d, R.drawable.ic_denali_difficulty_hard, R.color.color_difficulty_hard),
    Strenuous(dx8.m, tz8.d, R.drawable.ic_denali_difficulty_strenuous, R.color.color_difficulty_strenuous);

    public static final /* synthetic */ yra g;
    public final x8g b;
    public final ufx c;
    public final int d;
    public final int e;

    static {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        g = new yra(sf9VarArr);
    }

    public sf9(x8g x8gVar, ufx ufxVar, int i, int i2) {
        super(str, i);
        this.b = x8gVar;
        this.c = ufxVar;
        this.d = i;
        this.e = i2;
    }

    public static wra getEntries() {
        return g;
    }

    public static sf9 valueOf(String str) {
        return (sf9) Enum.valueOf(sf9.class, str);
    }

    public static sf9[] values() {
        return (sf9[]) f.clone();
    }

    public final int getColorResourceId() {
        return this.e;
    }

    public final int getIconResourceId() {
        return this.d;
    }

    public final x8g getIconSource() {
        return this.b;
    }

    public final ufx getIconTint() {
        return this.c;
    }

    public final int toLabelResourceId() {
        int i = rf9.a[ordinal()];
        if (i == 1) {
            return R.string.trail_difficulty_easy;
        }
        if (i == 2) {
            return R.string.trail_difficulty_medium;
        }
        if (i == 3) {
            return R.string.trail_difficulty_hard;
        }
        if (i == 4) {
            return R.string.trail_difficulty_strenuous;
        }
        k530.a();
        return 0;
    }

    @v39
    public static /* synthetic */ void getColorResourceId$annotations() {
    }

    @v39
    public static /* synthetic */ void getIconResourceId$annotations() {
    }
}
