package defpackage;

import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qx2 extends c4o {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx2(o7 o7Var) {
        super(false);
        this.e = o7Var;
    }

    @Override // defpackage.c4o
    public void a() {
        switch (this.d) {
            case 0:
                ((o7) this.e).r();
                break;
        }
    }

    @Override // defpackage.c4o
    public final void b() throws Exception {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((o7) obj).s();
                break;
            default:
                ContentListFragment contentListFragment = (ContentListFragment) obj;
                pw5 pw5Var = ContentListFragment.i1;
                re6 re6VarG0 = contentListFragment.g0();
                if (!Intrinsics.f(re6VarG0.y1.K(), Boolean.TRUE)) {
                    q6c.a(contentListFragment.V, contentListFragment.requireActivity().getOnBackPressedDispatcher());
                } else {
                    re6VarG0.W6(false);
                }
                break;
        }
    }

    @Override // defpackage.c4o
    public void c(ox2 ox2Var) {
        switch (this.d) {
            case 0:
                ((o7) this.e).t(ox2Var);
                break;
        }
    }

    @Override // defpackage.c4o
    public void d(ox2 ox2Var) {
        switch (this.d) {
            case 0:
                ((o7) this.e).u();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx2(ContentListFragment contentListFragment) {
        super(true);
        this.e = contentListFragment;
    }
}
