package defpackage;

import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qe implements Predicate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ qe(Function1 function1, byte b) {
        this.a = b;
        this.b = function1;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        byte b = this.a;
        Function1 function1 = this.b;
        switch (b) {
            case 0:
                return ((Boolean) ((z9) function1).invoke(obj)).booleanValue();
            case 1:
                return ((Boolean) ((b7a) function1).invoke(obj)).booleanValue();
            case 2:
                return ((Boolean) ((gzh) function1).invoke(obj)).booleanValue();
            default:
                return ((Boolean) ((f9s) function1).invoke(obj)).booleanValue();
        }
    }
}
