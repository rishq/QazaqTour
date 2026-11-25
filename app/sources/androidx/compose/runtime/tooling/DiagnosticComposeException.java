package androidx.compose.runtime.tooling;

import defpackage.ak5;
import defpackage.bk5;
import defpackage.oz4;
import defpackage.vei;
import defpackage.ykk;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/tooling/DiagnosticComposeException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DiagnosticComposeException extends RuntimeException {
    public final ak5 b;

    public DiagnosticComposeException(ak5 ak5Var) {
        this.b = ak5Var;
        if (ak5Var.b) {
            return;
        }
        int[] iArr = {201, 202, 204, 206, 207, 125, -127, 126665345, 200};
        List list = ak5Var.a;
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            bk5 bk5Var = (bk5) list.get(i);
            int i3 = bk5Var.a;
            int i4 = 0;
            while (true) {
                if (i4 >= 9) {
                    i4 = -1;
                    break;
                } else if (i3 == iArr[i4]) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 < 0) {
                if (bk5Var.a == 100) {
                    int i5 = i + 2;
                    if (i5 < size && ((bk5) list.get(i5)).a == 1000) {
                        break;
                    } else {
                        oz4.D(arrayList);
                    }
                } else {
                    arrayList.add(bk5Var);
                }
            }
            i = i2;
        }
        int size2 = arrayList.size();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[size2];
        for (int i6 = 0; i6 < size2; i6++) {
            stackTraceElementArr[i6] = new StackTraceElement("$$compose", "m$" + ((bk5) arrayList.get(i6)).a, "SourceFile", 1);
        }
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        ak5 ak5Var = this.b;
        if (!ak5Var.b) {
            return "Composition stack when thrown:";
        }
        StringBuilder sb = new StringBuilder("Composition stack when thrown:\n");
        vei veiVarB = a.b();
        List list = ak5Var.a;
        list.getClass();
        ykk ykkVar = new ykk(list);
        int iD = ykkVar.d();
        for (int i = 0; i < iD; i++) {
            ((bk5) ykkVar.get(i)).getClass();
        }
        vei veiVarA = a.a(veiVarB);
        veiVarA.getClass();
        ykk ykkVar2 = new ykk(veiVarA);
        int iD2 = ykkVar2.d();
        for (int i2 = 0; i2 < iD2; i2++) {
            String str = (String) ykkVar2.get(i2);
            sb.append("\tat ");
            sb.append(str);
            sb.append('\n');
        }
        return sb.toString();
    }
}
