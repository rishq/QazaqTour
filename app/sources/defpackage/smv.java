package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class smv implements Externalizable {
    public static final rmv d = new rmv(null);
    public Collection b;
    public final boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public smv(int i, Collection collection) {
        collection.getClass();
        this.b = collection;
        this.c = i;
    }

    private final Object readResolve() {
        return this.b;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Collection collectionA;
        objectInput.getClass();
        byte b = objectInput.readByte();
        int i = b & 1;
        if ((b & (-2)) != 0) {
            throw new InvalidObjectException(d6e.k("Unsupported flags value: ", b, CoreConstants.DOT));
        }
        int i2 = objectInput.readInt();
        if (i2 < 0) {
            throw new InvalidObjectException(d6e.k("Illegal size value: ", i2, CoreConstants.DOT));
        }
        int i3 = 0;
        if (i == 0) {
            vei veiVar = new vei(i2);
            while (i3 < i2) {
                veiVar.add(objectInput.readObject());
                i3++;
            }
            collectionA = a.a(veiVar);
        } else {
            if (i != 1) {
                throw new InvalidObjectException(d6e.k("Unsupported collection type tag: ", i, CoreConstants.DOT));
            }
            ptv ptvVar = new ptv(i2);
            while (i3 < i2) {
                ptvVar.add(objectInput.readObject());
                i3++;
            }
            collectionA = luv.a(ptvVar);
        }
        this.b = collectionA;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.getClass();
        objectOutput.writeByte(this.c ? 1 : 0);
        objectOutput.writeInt(this.b.size());
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            objectOutput.writeObject(it.next());
        }
    }

    public smv() {
        this(0, y9a.b);
    }
}
