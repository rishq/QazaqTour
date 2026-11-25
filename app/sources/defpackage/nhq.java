package defpackage;

import com.alltrails.alltrails.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 nhq[], still in use, count: 1, list:
  (r0v1 nhq[]) from 0x0033: CONSTRUCTOR (r0v1 nhq[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:52) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class nhq {
    Play(R.string.yir_story_carousel_header_play_button_label, ex8.q, "Play"),
    Pause(R.string.yir_story_carousel_header_pause_button_label, ex8.m, "Pause");

    public static final /* synthetic */ yra f;
    public final x8g b;
    public final int c;
    public final int d;

    static {
        zfx.a.getClass();
        mx8 mx8Var = mx8.a;
        f = new yra(nhqVarArr);
    }

    public nhq(int i, x8g x8gVar, String str) {
        super(str, i);
        this.b = x8gVar;
        this.c = i;
        this.d = i;
    }

    public static wra getEntries() {
        return f;
    }

    public static nhq valueOf(String str) {
        return (nhq) Enum.valueOf(nhq.class, str);
    }

    public static nhq[] values() {
        return (nhq[]) e.clone();
    }

    public final int getContentDescription() {
        return this.c;
    }

    public final x8g getIcon() {
        return this.b;
    }

    public final int getOnClickLabel() {
        return this.d;
    }
}
