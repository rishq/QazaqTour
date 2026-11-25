package defpackage;

import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class pk4 {
    public final ckl a;
    public final Regex b;
    public final Collection c;
    public final Function1 d;
    public final ej4[] e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pk4(ckl cklVar, ej4[] ej4VarArr, Function1 function1) {
        this(cklVar, null, null, function1, (ej4[]) Arrays.copyOf(ej4VarArr, ej4VarArr.length));
        cklVar.getClass();
    }

    public /* synthetic */ pk4(ckl cklVar, ej4[] ej4VarArr) {
        this(cklVar, ej4VarArr, f6.p);
    }

    public pk4(ckl cklVar, Regex regex, Collection collection, Function1 function1, ej4... ej4VarArr) {
        this.a = cklVar;
        this.b = regex;
        this.c = collection;
        this.d = function1;
        this.e = ej4VarArr;
    }

    public /* synthetic */ pk4(Collection collection, ej4[] ej4VarArr) {
        this(collection, ej4VarArr, f6.r);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pk4(Collection collection, ej4[] ej4VarArr, Function1 function1) {
        this(null, null, collection, function1, (ej4[]) Arrays.copyOf(ej4VarArr, ej4VarArr.length));
        collection.getClass();
    }
}
