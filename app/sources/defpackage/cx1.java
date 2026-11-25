package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cx1 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ double i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx1(fc9 fc9Var, double d, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.j = fc9Var;
        this.i = d;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                cx1 cx1Var = new cx1(obj2, continuation, (byte) 0);
                cx1Var.i = ((n3l) obj).a;
                return cx1Var;
            case 1:
                cx1 cx1Var2 = new cx1(obj2, continuation, (byte) 1);
                cx1Var2.i = ((ixa) obj).a;
                return cx1Var2;
            case 2:
                return new cx1((fc9) obj2, this.i, continuation);
            default:
                cx1 cx1Var3 = new cx1(obj2, continuation, (byte) 3);
                cx1Var3.i = ((ixa) obj).a;
                return cx1Var3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        Object obj3 = this.j;
        switch (b) {
            case 0:
                n3l n3lVar = (n3l) obj;
                double d = n3lVar.a;
                return ((cx1) create(n3lVar, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                double d2 = ((ixa) obj).a;
                cx1 cx1Var = new cx1(obj3, (Continuation) obj2, (byte) 1);
                cx1Var.i = d2;
                return cx1Var.invokeSuspend(Unit.a);
            case 2:
                return ((cx1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                double d3 = ((ixa) obj).a;
                cx1 cx1Var2 = new cx1(obj3, (Continuation) obj2, (byte) 3);
                cx1Var2.i = d3;
                return cx1Var2.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [y9a] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        b2f b2fVar;
        ?? arrayList;
        StringBuilder sb;
        byte b = this.h;
        Object obj2 = this.j;
        switch (b) {
            case 0:
                double d = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = ((ky1) obj2).y;
                do {
                    value = e6xVar.getValue();
                    b2fVar = (b2f) value;
                    if (b2fVar == null) {
                        b2fVar = new b2f(d, d);
                    } else if (d < b2fVar.a) {
                        b2fVar = new b2f(d, b2fVar.b);
                    }
                } while (!e6xVar.k(value, b2fVar));
                return Unit.a;
            case 1:
                double d2 = this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((zz5) obj2).b.b(new h55(d2));
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                fc9 fc9Var = (fc9) obj2;
                ov9 ov9Var = fc9Var.j;
                zgj zgjVar = (zgj) ov9Var.d;
                File file = new File(new File((File) ov9Var.b, "com.amplitude.diagnostics"), (String) ov9Var.h);
                byte b2 = 2;
                if (file.exists() && file.isDirectory()) {
                    arrayList = new ArrayList();
                    File[] fileArrListFiles = file.listFiles(new jm6(ov9Var, b2));
                    if (fileArrListFiles == null) {
                        fileArrListFiles = new File[0];
                    }
                    for (File file2 : fileArrListFiles) {
                        try {
                            try {
                                file2.getClass();
                                jc9 jc9VarX = ov9Var.X(file2);
                                if (jc9VarX != null) {
                                    arrayList.add(jc9VarX);
                                }
                                try {
                                    ov9.t(file2);
                                } catch (Exception e) {
                                    e = e;
                                    sb = new StringBuilder("DiagnosticsStorage: Failed to delete session directory ");
                                    sb.append(file2.getName());
                                    sb.append(": ");
                                    sb.append(e.getMessage());
                                    zgjVar.error(sb.toString());
                                }
                                break;
                            } catch (Throwable th) {
                                try {
                                    file2.getClass();
                                    ov9.t(file2);
                                    throw th;
                                } catch (Exception e2) {
                                    zgjVar.error("DiagnosticsStorage: Failed to delete session directory " + file2.getName() + ": " + e2.getMessage());
                                    throw th;
                                }
                            }
                        } catch (Exception e3) {
                            zgjVar.error("DiagnosticsStorage: Failed to load previous session " + file2.getName() + ": " + e3.getMessage());
                            try {
                                ov9.t(file2);
                            } catch (Exception e4) {
                                e = e4;
                                sb = new StringBuilder("DiagnosticsStorage: Failed to delete session directory ");
                                sb.append(file2.getName());
                                sb.append(": ");
                                sb.append(e.getMessage());
                                zgjVar.error(sb.toString());
                            }
                        }
                    }
                } else {
                    arrayList = y9a.b;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ln1.f0(fc9Var.d, fc9Var.e, null, new dc9(fc9Var, (jc9) it.next(), this.i, null, (byte) 1), 2);
                }
                return Unit.a;
            default:
                double d3 = this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((wic) obj2).a.b(new kb5(wf0.Feed, new Double(d3)));
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cx1(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
    }
}
