package defpackage;

import androidx.fragment.app.Fragment;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jvd extends lvd {
    public final /* synthetic */ h4e a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ vj c;
    public final /* synthetic */ uj d;
    public final /* synthetic */ Fragment e;

    public jvd(Fragment fragment, h4e h4eVar, AtomicReference atomicReference, vj vjVar, uj ujVar) {
        this.e = fragment;
        this.a = h4eVar;
        this.b = atomicReference;
        this.c = vjVar;
        this.d = ujVar;
    }

    @Override // defpackage.lvd
    public final void a() {
        Fragment fragment = this.e;
        this.b.set(((fk) this.a.apply(null)).d(fragment.generateActivityResultKey(), fragment, this.c, this.d));
    }
}
