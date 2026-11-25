package defpackage;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface ook extends azg {
    static nok w0(ook ookVar, int i, int i2, Function1 function1) {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        return ookVar.f0(i, i2, aaaVar, function1);
    }

    nok D0(int i, int i2, Map map, Function1 function1, Function1 function2);

    default nok f0(int i, int i2, Map map, Function1 function1) {
        return D0(i, i2, map, null, function1);
    }
}
