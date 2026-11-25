package kotlin.coroutines;

import defpackage.cls;
import defpackage.hk3;
import defpackage.i15;
import defpackage.k530;
import defpackage.oh5;
import defpackage.u;
import defpackage.xx4;
import io.netty.handler.codec.http.HttpConstants;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c implements CoroutineContext, Serializable {
    public final CoroutineContext b;
    public final CoroutineContext.Element c;

    public c(CoroutineContext.Element element, CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        this.b = coroutineContext;
        this.c = element;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        int iD = d();
        CoroutineContext[] coroutineContextArr = new CoroutineContext[iD];
        cls clsVar = new cls();
        fold(Unit.a, new hk3(coroutineContextArr, clsVar, HttpConstants.CR));
        if (clsVar.b == iD) {
            return new i15(coroutineContextArr);
        }
        k530.f("Check failed.");
        return null;
    }

    public final int d() {
        int i = 2;
        while (true) {
            CoroutineContext coroutineContext = this.b;
            this = coroutineContext instanceof c ? (c) coroutineContext : null;
            if (this == null) {
                return i;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        boolean zF;
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (cVar.d() == d()) {
                while (true) {
                    CoroutineContext.Element element = this.c;
                    if (!Intrinsics.f(cVar.get(element.getKey()), element)) {
                        zF = false;
                        break;
                    }
                    CoroutineContext coroutineContext = this.b;
                    if (!(coroutineContext instanceof c)) {
                        coroutineContext.getClass();
                        CoroutineContext.Element element2 = (CoroutineContext.Element) coroutineContext;
                        zF = Intrinsics.f(cVar.get(element2.getKey()), element2);
                        break;
                    }
                    this = (c) coroutineContext;
                }
                if (zF) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(this.b.fold(obj, function2), this.c);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(g gVar) {
        gVar.getClass();
        while (true) {
            CoroutineContext.Element element = this.c.get(gVar);
            if (element != null) {
                return element;
            }
            CoroutineContext coroutineContext = this.b;
            if (!(coroutineContext instanceof c)) {
                return coroutineContext.get(gVar);
            }
            this = (c) coroutineContext;
        }
    }

    public final int hashCode() {
        return this.c.hashCode() + this.b.hashCode();
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(g gVar) {
        gVar.getClass();
        CoroutineContext.Element element = this.c;
        CoroutineContext.Element element2 = element.get(gVar);
        CoroutineContext coroutineContext = this.b;
        if (element2 != null) {
            return coroutineContext;
        }
        CoroutineContext coroutineContextMinusKey = coroutineContext.minusKey(gVar);
        if (coroutineContextMinusKey == coroutineContext) {
            return this;
        }
        return coroutineContextMinusKey == h.b ? element : new c(element, coroutineContextMinusKey);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        return coroutineContext == h.b ? this : (CoroutineContext) coroutineContext.fold(this, new oh5((byte) 10));
    }

    public final String toString() {
        return u.o(new StringBuilder("["), (String) fold("", new xx4((byte) 2)), ']');
    }
}
