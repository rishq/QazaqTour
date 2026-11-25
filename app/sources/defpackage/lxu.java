package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lxu implements cbg {
    public final cbg a;
    public final Object b = new Object();
    public boolean c;
    public qz3 d;

    public lxu(cbg cbgVar) {
        this.a = cbgVar;
    }

    @Override // defpackage.cbg
    public final void a(long j, qz3 qz3Var) {
        qz3Var.getClass();
        synchronized (this.b) {
            this.c = true;
            this.d = qz3Var;
            Unit unit = Unit.a;
        }
        cbg cbgVar = this.a;
        if (cbgVar != null) {
            cbgVar.a(j, new qz3(this, (byte) 1));
        } else {
            chj.F("ScreenFlashWrapper", "apply: screenFlash is null!");
            c();
        }
    }

    public final void b() {
        synchronized (this.b) {
            try {
                if (this.c) {
                    cbg cbgVar = this.a;
                    if (cbgVar != null) {
                        cbgVar.clear();
                    } else {
                        chj.F("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                    }
                } else {
                    chj.c0("ScreenFlashWrapper", "completePendingScreenFlashClear: none pending!");
                }
                this.c = false;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.b) {
            try {
                qz3 qz3Var = this.d;
                if (qz3Var != null) {
                    qz3Var.a();
                }
                this.d = null;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.cbg
    public final void clear() {
        b();
    }
}
