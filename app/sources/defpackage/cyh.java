package defpackage;

import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cyh extends psg {
    public final /* synthetic */ x9l k;
    public final /* synthetic */ LinkedHashSet l;
    public final /* synthetic */ Function1 m;

    public cyh(x9l x9lVar, LinkedHashSet linkedHashSet, Function1 function1) {
        this.k = x9lVar;
        this.l = linkedHashSet;
        this.m = function1;
    }

    @Override // defpackage.psg
    public final boolean s(Object obj) {
        x9l x9lVar = (x9l) obj;
        x9lVar.getClass();
        if (x9lVar == this.k) {
            return true;
        }
        kuk kukVarD0 = x9lVar.d0();
        kukVarD0.getClass();
        if (!(kukVarD0 instanceof eyh)) {
            return true;
        }
        this.l.addAll((Collection) this.m.invoke(kukVarD0));
        return false;
    }
}
