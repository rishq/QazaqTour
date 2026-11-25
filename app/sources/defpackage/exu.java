package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.StringJoiner;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class exu implements Function {
    public final exu a;
    public final ArrayList b;

    public exu(exu exuVar, ArrayList arrayList) {
        this.a = exuVar;
        this.b = arrayList;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Object objApply;
        ut2 ut2Var = (ut2) obj;
        exu exuVar = this.a;
        if (exuVar != null && (objApply = exuVar.apply(ut2Var)) != null) {
            return objApply;
        }
        Iterator it = this.b.iterator();
        if (it.hasNext()) {
            throw u.e(it);
        }
        return null;
    }

    public final String toString() {
        StringJoiner stringJoiner = new StringJoiner(", ", "ScopeConfiguratorImpl{", "}");
        exu exuVar = this.a;
        if (exuVar != null) {
            stringJoiner.add("baseScopeConfigurator=" + exuVar);
        }
        stringJoiner.add("conditions=" + ((String) this.b.stream().map(new wc2((byte) 8)).collect(Collectors.joining(",", "[", "]"))));
        return stringJoiner.toString();
    }
}
