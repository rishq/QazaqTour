package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 gkq[], still in use, count: 1, list:
  (r0v1 gkq[]) from 0x002f: CONSTRUCTOR (r0v1 gkq[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:48) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes4.dex */
public final class gkq implements hkq {
    BePrepared(R.string.plus_ed_section_be_prepared),
    Navigate(R.string.plus_ed_section_navigate),
    Basics(R.string.plus_ed_section_basics);

    public static final /* synthetic */ yra d;
    public final int b;

    static {
        d = new yra(gkqVarArr);
    }

    public gkq(int i) {
        super(str, i);
        this.b = i;
    }

    public static wra getEntries() {
        return d;
    }

    public static gkq valueOf(String str) {
        return (gkq) Enum.valueOf(gkq.class, str);
    }

    public static gkq[] values() {
        return (gkq[]) c.clone();
    }

    public final List<hkq> getSectionList() {
        ujq[] ujqVarArrValues = ujq.values();
        ArrayList arrayList = new ArrayList();
        for (ujq ujqVar : ujqVarArrValues) {
            if (ujqVar.getSection() == this) {
                arrayList.add(ujqVar);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ujq) it.next()).getMenuContent());
        }
        return CollectionsKt.s0(a.c(this), arrayList2);
    }

    public final int getTitleRes() {
        return this.b;
    }
}
