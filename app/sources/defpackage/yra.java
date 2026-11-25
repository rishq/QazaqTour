package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yra extends v3 implements wra, RandomAccess, Serializable {
    public final Enum[] c;

    public yra(Enum[] enumArr) {
        enumArr.getClass();
        this.c = enumArr;
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new asa(this.c);
    }

    @Override // defpackage.x1, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r3 = (Enum) obj;
        return ((Enum) w52.C(r3.ordinal(), this.c)) == r3;
    }

    @Override // defpackage.x1
    public final int d() {
        return this.c.length;
    }

    @Override // java.util.List
    public final Object get(int i) {
        r3 r3Var = v3.b;
        Enum[] enumArr = this.c;
        int length = enumArr.length;
        r3Var.getClass();
        r3.b(i, length);
        return enumArr[i];
    }

    @Override // defpackage.v3, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) w52.C(iOrdinal, this.c)) == r3) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // defpackage.v3, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r3 = (Enum) obj;
        int iOrdinal = r3.ordinal();
        if (((Enum) w52.C(iOrdinal, this.c)) == r3) {
            return iOrdinal;
        }
        return -1;
    }
}
