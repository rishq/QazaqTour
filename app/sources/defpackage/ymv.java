package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ymv implements Externalizable {
    public static final xmv c = new xmv(null);
    public Map b;

    public ymv() {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.b = aaaVar;
    }

    private final Object readResolve() {
        return this.b;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        objectInput.getClass();
        byte b = objectInput.readByte();
        if (b != 0) {
            throw new InvalidObjectException(fbu.f(b, "Unsupported flags value: "));
        }
        int i = objectInput.readInt();
        if (i < 0) {
            throw new InvalidObjectException(d6e.k("Illegal size value: ", i, CoreConstants.DOT));
        }
        bqj bqjVar = new bqj(i);
        for (int i2 = 0; i2 < i; i2++) {
            bqjVar.put(objectInput.readObject(), objectInput.readObject());
        }
        this.b = bqjVar.b();
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.getClass();
        objectOutput.writeByte(0);
        objectOutput.writeInt(this.b.size());
        for (Map.Entry entry : this.b.entrySet()) {
            objectOutput.writeObject(entry.getKey());
            objectOutput.writeObject(entry.getValue());
        }
    }

    public ymv(bqj bqjVar) {
        this.b = bqjVar;
    }
}
