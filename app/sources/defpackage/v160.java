package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v160 implements Iterator {
    public static final /* synthetic */ v160[] b;
    public static final v160 zza;

    static {
        v160 v160Var = new v160("INSTANCE", 0);
        zza = v160Var;
        b = new v160[]{v160Var};
    }

    public static v160[] values() {
        return (v160[]) b.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        oz50.o("no calls to next() since the last call to remove()", false);
    }
}
