package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class l4h implements Iterator {
    public static final l4h INSTANCE;
    public static final /* synthetic */ l4h[] b;

    static {
        l4h l4hVar = new l4h("INSTANCE", 0);
        INSTANCE = l4hVar;
        b = new l4h[]{l4hVar};
    }

    public static l4h valueOf(String str) {
        return (l4h) Enum.valueOf(l4h.class, str);
    }

    public static l4h[] values() {
        return (l4h[]) b.clone();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        ln1.E("no calls to next() since the last call to remove()", false);
    }
}
