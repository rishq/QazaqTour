package defpackage;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class inf extends e86 implements l7c {
    public final r5x k0;
    public final p5x l0;
    public final ArrayList m0;

    public inf(r5x r5xVar, p5x p5xVar) {
        super(r5xVar);
        this.m0 = new ArrayList();
        this.k0 = r5xVar;
        this.l0 = p5xVar;
    }

    @Override // defpackage.e86, defpackage.gls
    public final w86 a() {
        return s();
    }

    public final void q(Object... objArr) {
        Collections.addAll(this.m0, objArr);
    }

    public final void r() {
        super.apply();
    }

    public knf s() {
        return null;
    }

    @Override // defpackage.e86, defpackage.gls
    public void apply() {
    }
}
