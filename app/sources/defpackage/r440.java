package defpackage;

import android.content.Context;
import android.util.Base64;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r440 extends d540 {
    public static final dhh j = new dhh((byte) 1);
    public final Context i;

    public r440(k440 k440Var, z140 z140Var, int i, Context context) {
        super(k440Var, "Ao1l1J/gSn9Cy+MApMOTpHsBjuoY9zqSxq1+8qf+G4tKnVjUtrc2evw0XGJczOw/", "2yEUF0yl11FlF7CO4+/ZW6XNRqnQG1tr8tD2OdUjlVM=", z140Var, i, 29);
        this.i = context;
    }

    @Override // defpackage.d540
    public final void a() {
        z140 z140Var = this.e;
        z140Var.d();
        m240.F0((m240) z140Var.c, "E");
        AtomicReference atomicReferenceB = j.b(this.i.getPackageName());
        if (atomicReferenceB.get() == null) {
            synchronized (atomicReferenceB) {
                try {
                    if (atomicReferenceB.get() == null) {
                        atomicReferenceB.set((String) this.f.invoke(null, this.i));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        String str = (String) atomicReferenceB.get();
        synchronized (this.e) {
            z140 z140Var2 = this.e;
            String strEncodeToString = Base64.encodeToString(str.getBytes(), 11);
            z140Var2.d();
            m240.F0((m240) z140Var2.c, strEncodeToString);
        }
    }
}
