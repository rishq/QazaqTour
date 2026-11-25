package defpackage;

import android.os.Bundle;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ppu {
    public static final xzo a;

    static {
        d9b d9bVar = new d9b();
        jqu jquVar = jqu.a;
        uos uosVar = tos.a;
        d9bVar.d(uosVar.b(Bundle.class), jquVar);
        d9bVar.e(uosVar.b(vhl.class), new fmt((byte) 28));
        xzo xzoVarG = d9bVar.g();
        d9b d9bVar2 = new d9b();
        d9bVar2.d(uosVar.b(Size.class), shw.a);
        d9bVar2.d(uosVar.b(SizeF.class), ohw.a);
        d9bVar2.e(uosVar.b(SparseArray.class), new fmt((byte) 29));
        xzo xzoVarG2 = d9bVar2.g();
        xzo xzoVar = env.a;
        d9b d9bVar3 = new d9b();
        xzoVarG.a(d9bVar3);
        xzoVarG2.a(d9bVar3);
        a = d9bVar3.g();
    }
}
