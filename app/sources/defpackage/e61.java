package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.r;
import androidx.fragment.app.y;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e61 extends unh implements Function1 {
    public final /* synthetic */ y h;
    public final /* synthetic */ bwd i;
    public final /* synthetic */ Context j;
    public final /* synthetic */ Class k;
    public final /* synthetic */ uhl l;
    public final /* synthetic */ wyd m;
    public final /* synthetic */ Bundle n;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e61(y yVar, bwd bwdVar, Context context, Class cls, uhl uhlVar, wyd wydVar, Bundle bundle, int i) {
        super(1);
        this.h = yVar;
        this.i = bwdVar;
        this.j = context;
        this.k = cls;
        this.l = uhlVar;
        this.m = wydVar;
        this.n = bundle;
        this.o = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        zks zksVar = new zks();
        bwd bwdVar = this.i;
        int id = bwdVar.a().getId();
        y yVar = this.h;
        Fragment fragmentE = yVar.E(id);
        wyd wydVar = this.m;
        if (fragmentE == null) {
            r rVarM = yVar.M();
            this.j.getClassLoader();
            fragmentE = rVarM.a(this.k.getName());
            fragmentE.setInitialSavedState((Fragment.SavedState) wydVar.a.getValue());
            fragmentE.setArguments(this.n);
            a aVar = new a(yVar);
            aVar.p = true;
            aVar.b(bwdVar.a(), fragmentE, String.valueOf(this.o));
            if (yVar.T()) {
                zksVar.b = true;
                fragmentE.getLifecycle().a(new c61(zksVar, fragmentE));
                if (aVar.g) {
                    k530.f("This transaction is already being added to the back stack");
                    return null;
                }
                aVar.h = false;
                aVar.r.A(aVar, true);
            } else {
                aVar.i();
            }
        }
        Fragment fragment = fragmentE;
        yVar.W(bwdVar.a());
        ((Function1) this.l.getValue()).invoke(fragment);
        return new d61(yVar, fragment, wydVar, zksVar, (byte) 0);
    }
}
