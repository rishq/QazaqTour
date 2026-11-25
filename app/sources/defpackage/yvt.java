package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yvt extends yuh {
    public static final yvt c = new yvt("Undefined intrinsics block and it is required", 0);
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yvt(String str, byte b) {
        super(str);
        this.b = b;
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        switch (this.b) {
            case 0:
                int size = list.size();
                if (size == 0) {
                    return ook.w0(ookVar, b96.j(j), b96.i(j), bro.k);
                }
                if (size == 1) {
                    jdq jdqVarS = ((znk) list.get(0)).S(j);
                    return ook.w0(ookVar, e96.g(jdqVarS.b, j), e96.f(jdqVarS.c, j), new ld1(jdqVarS, (byte) 2));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i = 0; i < size2; i++) {
                    jdq jdqVarS2 = ((znk) list.get(i)).S(j);
                    iMax = Math.max(jdqVarS2.b, iMax);
                    iMax2 = Math.max(jdqVarS2.c, iMax2);
                    arrayList.add(jdqVarS2);
                }
                return ook.w0(ookVar, e96.g(iMax, j), e96.f(iMax2, j), new m51(arrayList, (byte) 2));
            default:
                throw new IllegalStateException("Undefined measure and it is required");
        }
    }
}
