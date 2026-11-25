package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h0i implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ j0i c;

    public /* synthetic */ h0i(j0i j0iVar, byte b) {
        this.b = b;
        this.c = j0iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        j0i j0iVar = this.c;
        switch (b) {
            case 0:
                jzh jzhVar = (jzh) j0iVar.p.invoke();
                int iA = jzhVar.a();
                int i = 0;
                while (i < iA) {
                    if (jzhVar.e(i).equals(obj)) {
                        return Integer.valueOf(i);
                    }
                    i++;
                }
                i = -1;
                return Integer.valueOf(i);
            default:
                int iIntValue = ((Integer) obj).intValue();
                jzh jzhVar2 = (jzh) j0iVar.p.invoke();
                if (iIntValue < 0 || iIntValue >= jzhVar2.a()) {
                    StringBuilder sbO = fbu.o(iIntValue, "Can't scroll to index ", ", it is out of bounds [0, ");
                    sbO.append(jzhVar2.a());
                    sbO.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
                    jmg.a(sbO.toString());
                }
                ln1.f0(j0iVar.Q0(), null, null, new cq7(j0iVar, iIntValue, null, (byte) 4), 3);
                return Boolean.TRUE;
        }
    }
}
