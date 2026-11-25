package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kvt extends vzg {
    public final /* synthetic */ uut b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kvt(String[] strArr, uut uutVar) {
        super(strArr);
        this.b = uutVar;
    }

    @Override // defpackage.vzg
    public final void a(Set set) {
        set.getClass();
        mz1 mz1VarG0 = mz1.G0();
        vke vkeVar = new vke(this.b, (byte) 21);
        if (mz1VarG0.H0()) {
            vkeVar.run();
        } else {
            mz1VarG0.I0(vkeVar);
        }
    }
}
