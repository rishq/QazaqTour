package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qj3 implements mok {
    public static final qj3 b = new qj3(0);
    public static final qj3 c = new qj3(1);
    public static final qj3 d = new qj3(2);
    public static final ij e = new ij((byte) 28);
    public static final qj3 f = new qj3(3);
    public static final qj3 g = new qj3(4);
    public static final qj3 h = new qj3(5);
    public final /* synthetic */ byte a;

    public /* synthetic */ qj3(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        znk znkVar;
        switch (this.a) {
            case 0:
                return ook.w0(ookVar, b96.j(j), b96.i(j), new ij(HttpConstants.CR));
            case 1:
                list.getClass();
                int size = list.size();
                if (size == 1) {
                    znkVar = (znk) list.get(0);
                } else {
                    if (size != 2) {
                        k530.f("Must have only a shadow and/or a target measurable");
                        return null;
                    }
                    znkVar = (znk) list.get(1);
                }
                jdq jdqVarS = znkVar.S(j);
                int i = jdqVarS.b;
                int i2 = jdqVarS.c;
                return ook.w0(ookVar, i, i2, new gl4(list, i, i2, jdqVarS));
            case 2:
                return ook.w0(ookVar, b96.h(j), b96.g(j), e);
            case 3:
                return ook.w0(ookVar, b96.j(j), b96.i(j), new hyf((byte) 16));
            case 4:
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                int iMax = 0;
                int iMax2 = 0;
                for (int i3 = 0; i3 < size2; i3++) {
                    jdq jdqVarS2 = ((znk) list.get(i3)).S(j);
                    iMax = Math.max(iMax, jdqVarS2.b);
                    iMax2 = Math.max(iMax2, jdqVarS2.c);
                    arrayList.add(jdqVarS2);
                }
                return ook.w0(ookVar, iMax, iMax2, new xf1(arrayList, (byte) 6));
            default:
                return ook.w0(ookVar, b96.f(j) ? b96.h(j) : 0, b96.e(j) ? b96.g(j) : 0, new ftu((byte) 18));
        }
    }
}
