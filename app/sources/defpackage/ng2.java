package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.ktor.websocket.Frame;
import io.ktor.websocket.WebSocketDeflateExtension;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ng2 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;

    public /* synthetic */ ng2(int i, byte b) {
        this.b = b;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        int i = this.c;
        switch (b) {
            case 0:
                qc1 qc1Var = (qc1) obj;
                qc1Var.getClass();
                return qc1.f(qc1Var, 0, uq50.o0(i, 0, null, 6));
            case 1:
                qc1 qc1Var2 = (qc1) obj;
                qc1Var2.getClass();
                return qc1.g(qc1Var2, 0, uq50.o0(i, 0, null, 6));
            case 2:
                qc1 qc1Var3 = (qc1) obj;
                qc1Var3.getClass();
                return qc1.f(qc1Var3, 1, uq50.o0(i, 0, null, 6));
            case 3:
                qc1 qc1Var4 = (qc1) obj;
                qc1Var4.getClass();
                return qc1.g(qc1Var4, 1, uq50.o0(i, 0, null, 6));
            case 4:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.p(mivVar, i);
                return Unit.a;
            case 5:
                ((Integer) obj).intValue();
                throw new IndexOutOfBoundsException(d6e.k("Collection doesn't contain element at index ", i, CoreConstants.DOT));
            case 6:
                return Integer.valueOf(((Integer) obj).intValue() * i);
            case 7:
                return Integer.valueOf((-((Integer) obj).intValue()) * i);
            case 8:
                return Integer.valueOf(((Integer) obj).intValue() * i);
            case 9:
                return Integer.valueOf(((Integer) obj).intValue() * i);
            case 10:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                jiv.p(mivVar2, i);
                return Unit.a;
            case 11:
                miv mivVar3 = (miv) obj;
                mivVar3.getClass();
                jiv.p(mivVar3, i);
                return Unit.a;
            case 12:
                miv mivVar4 = (miv) obj;
                mivVar4.getClass();
                jiv.p(mivVar4, i);
                return Unit.a;
            case 13:
                miv mivVar5 = (miv) obj;
                mivVar5.getClass();
                jiv.p(mivVar5, i);
                return Unit.a;
            case 14:
                return Integer.valueOf(((Integer) obj).intValue() + i);
            case 15:
                return Integer.valueOf(((Integer) obj).intValue() + i);
            case 16:
                miv mivVar6 = (miv) obj;
                mivVar6.getClass();
                jiv.f(mivVar6, new ez4(i + 1));
                return Unit.a;
            case 17:
                Integer num = (Integer) obj;
                num.getClass();
                return Boolean.valueOf(num.intValue() == i);
            default:
                return Boolean.valueOf(WebSocketDeflateExtension.Config.compressIfBiggerThan$lambda$4(i, (Frame) obj));
        }
    }
}
