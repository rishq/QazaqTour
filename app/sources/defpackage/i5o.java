package defpackage;

import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i5o implements jg4 {
    public final long a;
    public final ngv b;
    public final ng4 c;

    public i5o(long j, ngv ngvVar, ng4 ng4Var) {
        ng4Var.getClass();
        this.a = j;
        this.b = ngvVar;
        this.c = ng4Var;
    }

    @Override // defpackage.jg4
    public final void a(Fragment fragment) {
        fragment.getClass();
        ng4 ng4Var = this.c;
        ng4Var.getClass();
        Resources resources = fragment.getResources();
        resources.getClass();
        Pair pairM = hvo.M(this.b, this.a, resources);
        hvo.F(ng4Var.a, fragment, (String) pairM.b, (qzi) pairM.c, false);
    }
}
