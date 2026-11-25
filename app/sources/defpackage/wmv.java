package defpackage;

import com.typesafe.config.ConfigException;
import io.ktor.sse.ServerSentEventKt;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.Externalizable;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.ObjectStreamException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wmv extends i2 implements Externalizable {
    public gt5 c;
    public boolean d;

    public wmv(gt5 gt5Var) {
        super(null);
        this.c = gt5Var;
        this.d = false;
    }

    public static umv Q(DataInput dataInput) throws IOException {
        int unsignedByte = dataInput.readUnsignedByte();
        umv umvVar = umv.UNKNOWN;
        if (unsignedByte != umvVar.ordinal()) {
            return unsignedByte < umv.values().length ? umv.values()[unsignedByte] : umvVar;
        }
        k530.n(d6e.h(unsignedByte, "field code ", " is not supposed to be on the wire"));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.String] */
    public static ecw R(DataInput dataInput, ecw ecwVar) throws IOException {
        EnumMap enumMap = new EnumMap(umv.class);
        while (true) {
            umv umvVarQ = Q(dataInput);
            ?? utf = 0;
            utf = 0;
            utf = 0;
            switch (tmv.a[umvVarQ.ordinal()]) {
                case 1:
                    dataInput.readInt();
                    utf = dataInput.readUTF();
                    break;
                case 2:
                    dataInput.readInt();
                    utf = Integer.valueOf(dataInput.readInt());
                    break;
                case 3:
                    dataInput.readInt();
                    utf = Integer.valueOf(dataInput.readInt());
                    break;
                case 4:
                    dataInput.readInt();
                    utf = Integer.valueOf(dataInput.readUnsignedByte());
                    break;
                case 5:
                    dataInput.readInt();
                    utf = dataInput.readUTF();
                    break;
                case 6:
                    dataInput.readInt();
                    utf = dataInput.readUTF();
                    break;
                case 7:
                    dataInput.readInt();
                    int i = dataInput.readInt();
                    utf = new ArrayList(i);
                    for (int i2 = 0; i2 < i; i2++) {
                        utf.add(dataInput.readUTF());
                    }
                    break;
                case 8:
                case 9:
                case 10:
                    dataInput.readInt();
                    utf = "";
                    break;
                case 11:
                    Map mapH = ecwVar != null ? ecwVar.h() : Collections.EMPTY_MAP;
                    EnumMap enumMap2 = new EnumMap((Map) enumMap);
                    Iterator it = mapH.entrySet().iterator();
                    while (it.hasNext()) {
                        umv umvVar = (umv) ((Map.Entry) it.next()).getKey();
                        if (!enumMap.containsKey(umvVar)) {
                            switch (dcw.a[umvVar.ordinal()]) {
                                case 1:
                                    enumMap2.put(umvVar, mapH.get(umvVar));
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                    enumMap2.put(umvVar, mapH.get(umvVar));
                                    break;
                                case 5:
                                    umv umvVar2 = umv.ORIGIN_NULL_URL;
                                    if (enumMap.containsKey(umvVar2)) {
                                        enumMap2.remove(umvVar2);
                                    } else {
                                        enumMap2.put(umvVar, mapH.get(umvVar));
                                    }
                                    break;
                                case 6:
                                    umv umvVar3 = umv.ORIGIN_NULL_RESOURCE;
                                    if (enumMap.containsKey(umvVar3)) {
                                        enumMap2.remove(umvVar3);
                                    } else {
                                        enumMap2.put(umvVar, mapH.get(umvVar));
                                    }
                                    break;
                                case 7:
                                    umv umvVar4 = umv.ORIGIN_NULL_COMMENTS;
                                    if (enumMap.containsKey(umvVar4)) {
                                        enumMap2.remove(umvVar4);
                                    } else {
                                        enumMap2.put(umvVar, mapH.get(umvVar));
                                    }
                                    break;
                                case 8:
                                case 9:
                                case 10:
                                    p7t.k("applying fields, base object should not contain ", umvVar, ServerSentEventKt.SPACE, mapH);
                                    return null;
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                    gww.k(umvVar, "should not appear here: ");
                                    return null;
                            }
                        }
                    }
                    if (enumMap2.isEmpty()) {
                        return null;
                    }
                    String str = (String) enumMap2.get(umv.ORIGIN_DESCRIPTION);
                    Integer num = (Integer) enumMap2.get(umv.ORIGIN_LINE_NUMBER);
                    Integer num2 = (Integer) enumMap2.get(umv.ORIGIN_END_LINE_NUMBER);
                    Number number = (Number) enumMap2.get(umv.ORIGIN_TYPE);
                    if (number == null) {
                        k530.n("Missing ORIGIN_TYPE field");
                        return null;
                    }
                    sbo sboVar = number.byteValue() < sbo.values().length ? sbo.values()[number.byteValue()] : sbo.GENERIC;
                    String str2 = (String) enumMap2.get(umv.ORIGIN_URL);
                    String str3 = (String) enumMap2.get(umv.ORIGIN_RESOURCE);
                    List list = (List) enumMap2.get(umv.ORIGIN_COMMENTS);
                    return new ecw(str, num != null ? num.intValue() : -1, num2 != null ? num2.intValue() : -1, sboVar, str2, (sboVar == sbo.RESOURCE && str3 == null) ? str : str3, list);
                case 12:
                case 13:
                case 14:
                case 15:
                    k530.e(umvVarQ, "Not expecting this field here: ");
                    return null;
                case 16:
                    int i3 = dataInput.readInt();
                    int iSkipBytes = dataInput.skipBytes(i3);
                    if (iSkipBytes < i3) {
                        dataInput.readFully(new byte[i3 - iSkipBytes]);
                    }
                    break;
            }
            if (utf != 0) {
                enumMap.put(umvVarQ, utf);
            }
        }
    }

    public static i2 S(DataInputStream dataInputStream, ecw ecwVar) throws IOException {
        i2 vr5Var;
        i2 ccwVar = null;
        ecw ecwVarR = null;
        while (true) {
            umv umvVarQ = Q(dataInputStream);
            if (umvVarQ == umv.END_MARKER) {
                if (ccwVar != null) {
                    return ccwVar;
                }
                k530.n("No value data found in serialization of value");
                return null;
            }
            if (umvVarQ == umv.VALUE_DATA) {
                if (ecwVarR == null) {
                    k530.n("Origin must be stored before value data");
                    return null;
                }
                dataInputStream.readInt();
                int unsignedByte = dataInputStream.readUnsignedByte();
                vmv vmvVar = unsignedByte < vmv.values().length ? vmv.values()[unsignedByte] : null;
                if (vmvVar == null) {
                    k530.n(fbu.f(unsignedByte, "Unknown serialized value type: "));
                    return null;
                }
                int i = 0;
                switch (tmv.b[vmvVar.ordinal()]) {
                    case 1:
                        ccwVar = new oq5(ecwVarR, dataInputStream.readBoolean());
                        continue;
                    case 2:
                        ccwVar = new ks5(ecwVarR);
                        continue;
                    case 3:
                        ccwVar = new tr5(ecwVarR, dataInputStream.readInt(), dataInputStream.readUTF());
                        continue;
                    case 4:
                        vr5Var = new vr5(ecwVarR, dataInputStream.readLong(), dataInputStream.readUTF());
                        break;
                    case 5:
                        vr5Var = new yq5(ecwVarR, dataInputStream.readDouble(), dataInputStream.readUTF());
                        break;
                    case 6:
                        ccwVar = new bt5(ecwVarR, dataInputStream.readUTF());
                        continue;
                    case 7:
                        int i2 = dataInputStream.readInt();
                        ArrayList arrayList = new ArrayList(i2);
                        while (i < i2) {
                            arrayList.add(S(dataInputStream, ecwVarR));
                            i++;
                        }
                        ccwVar = new acw(ecwVarR, arrayList, s9t.b(arrayList));
                        continue;
                    case 8:
                        int i3 = dataInputStream.readInt();
                        HashMap map = new HashMap(i3);
                        while (i < i3) {
                            map.put(dataInputStream.readUTF(), S(dataInputStream, ecwVarR));
                            i++;
                        }
                        ccwVar = new ccw(ecwVarR, map);
                        continue;
                    default:
                        k530.e(vmvVar, "Unhandled serialized value type: ");
                        return null;
                }
                ccwVar = vr5Var;
            } else if (umvVarQ == umv.VALUE_ORIGIN) {
                dataInputStream.readInt();
                ecwVarR = R(dataInputStream, ecwVar);
            } else {
                int i4 = dataInputStream.readInt();
                int iSkipBytes = dataInputStream.skipBytes(i4);
                if (iSkipBytes < i4) {
                    dataInputStream.readFully(new byte[i4 - iSkipBytes]);
                }
            }
        }
    }

    public static ConfigException.BugOrBroken T() {
        return new ConfigException.BugOrBroken(wmv.class.getName().concat(" should not exist outside of serialization"), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.EnumMap] */
    public static void U(DataOutputStream dataOutputStream, ecw ecwVar, ecw ecwVar2) throws IOException {
        ?? enumMap;
        if (ecwVar != null) {
            Map mapH = ecwVar2 != null ? ecwVar2.h() : Collections.EMPTY_MAP;
            EnumMap enumMapH = ecwVar.h();
            enumMap = new EnumMap((Map) enumMapH);
            for (Map.Entry entry : mapH.entrySet()) {
                umv umvVar = (umv) entry.getKey();
                if (enumMap.containsKey(umvVar) && rr5.a(entry.getValue(), enumMap.get(umvVar))) {
                    enumMap.remove(umvVar);
                } else if (enumMap.containsKey(umvVar)) {
                    continue;
                } else {
                    switch (dcw.a[umvVar.ordinal()]) {
                        case 1:
                            gww.k(enumMapH, "origin missing description field? ");
                            return;
                        case 2:
                            enumMap.put(umv.ORIGIN_LINE_NUMBER, -1);
                            break;
                        case 3:
                            enumMap.put(umv.ORIGIN_END_LINE_NUMBER, -1);
                            break;
                        case 4:
                            yll.n("should always be an ORIGIN_TYPE field", null);
                            return;
                        case 5:
                            enumMap.put(umv.ORIGIN_NULL_URL, "");
                            break;
                        case 6:
                            enumMap.put(umv.ORIGIN_NULL_RESOURCE, "");
                            break;
                        case 7:
                            enumMap.put(umv.ORIGIN_NULL_COMMENTS, "");
                            break;
                        case 8:
                        case 9:
                        case 10:
                            p7t.k("computing delta, base object should not contain ", umvVar, ServerSentEventKt.SPACE, mapH);
                            return;
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                            gww.k(umvVar, "should not appear here: ");
                            return;
                    }
                }
            }
        } else {
            enumMap = Collections.EMPTY_MAP;
        }
        for (Map.Entry entry2 : enumMap.entrySet()) {
            umv umvVar2 = (umv) entry2.getKey();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream);
            Object value = entry2.getValue();
            switch (tmv.a[umvVar2.ordinal()]) {
                case 1:
                    dataOutputStream2.writeUTF((String) value);
                    break;
                case 2:
                    dataOutputStream2.writeInt(((Integer) value).intValue());
                    break;
                case 3:
                    dataOutputStream2.writeInt(((Integer) value).intValue());
                    break;
                case 4:
                    dataOutputStream2.writeByte(((Integer) value).intValue());
                    break;
                case 5:
                    dataOutputStream2.writeUTF((String) value);
                    break;
                case 6:
                    dataOutputStream2.writeUTF((String) value);
                    break;
                case 7:
                    List list = (List) value;
                    dataOutputStream2.writeInt(list.size());
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        dataOutputStream2.writeUTF((String) it.next());
                    }
                    break;
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    k530.e(umvVar2, "Unhandled field from origin: ");
                    return;
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            dataOutputStream.writeByte(umvVar2.ordinal());
            dataOutputStream.writeInt(byteArray.length);
            dataOutputStream.write(byteArray);
        }
        dataOutputStream.writeByte(umv.END_MARKER.ordinal());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0074  */
    /* JADX WARN: Code duplicated, block: B:24:0x008b A[LOOP:0: B:22:0x0085->B:24:0x008b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bc A[LOOP:1: B:26:0x00b6->B:28:0x00bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:33:0x0109  */
    /* JADX WARN: Multi-variable type inference failed */
    public static void V(DataOutputStream dataOutputStream, gt5 gt5Var, ecw ecwVar) throws IOException {
        vmv vmvVar;
        ur5 ur5Var;
        Iterator it;
        ms5 ms5Var;
        umv umvVar = umv.VALUE_ORIGIN;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        U(new DataOutputStream(byteArrayOutputStream), ((i2) gt5Var).b, ecwVar);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        dataOutputStream.writeByte(umvVar.ordinal());
        dataOutputStream.writeInt(byteArray.length);
        dataOutputStream.write(byteArray);
        umv umvVar2 = umv.VALUE_DATA;
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream2);
        vmv vmvVar2 = vmv.NULL;
        ht5 ht5VarL = gt5Var.l();
        if (ht5VarL == ht5.NUMBER) {
            if (gt5Var instanceof tr5) {
                vmvVar = vmv.INT;
            } else {
                if (!(gt5Var instanceof vr5)) {
                    if (gt5Var instanceof yq5) {
                        vmvVar = vmv.DOUBLE;
                    }
                    gww.k(gt5Var, "don't know how to serialize ");
                    return;
                }
                vmvVar = vmv.LONG;
            }
            dataOutputStream2.writeByte(vmvVar.ordinal());
            switch (tmv.b[vmvVar.ordinal()]) {
                case 1:
                    dataOutputStream2.writeBoolean(((oq5) gt5Var).c);
                    break;
                case 3:
                    dataOutputStream2.writeInt(((tr5) gt5Var).d);
                    dataOutputStream2.writeUTF(((ls5) gt5Var).M());
                    break;
                case 4:
                    dataOutputStream2.writeLong(((vr5) gt5Var).d);
                    dataOutputStream2.writeUTF(((ls5) gt5Var).M());
                    break;
                case 5:
                    dataOutputStream2.writeDouble(((yq5) gt5Var).d);
                    dataOutputStream2.writeUTF(((ls5) gt5Var).M());
                    break;
                case 6:
                    dataOutputStream2.writeUTF(((dt5) gt5Var).c);
                    break;
                case 7:
                    ur5Var = (ur5) gt5Var;
                    dataOutputStream2.writeInt(ur5Var.size());
                    it = ur5Var.iterator();
                    while (it.hasNext()) {
                        V(dataOutputStream2, (gt5) it.next(), ((i2) ur5Var).b);
                    }
                    break;
                case 8:
                    ms5Var = (ms5) gt5Var;
                    dataOutputStream2.writeInt(ms5Var.size());
                    for (Map.Entry entry : ms5Var.entrySet()) {
                        dataOutputStream2.writeUTF((String) entry.getKey());
                        V(dataOutputStream2, (gt5) entry.getValue(), ((i2) ms5Var).b);
                    }
                    break;
            }
            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
            dataOutputStream.writeByte(umvVar2.ordinal());
            dataOutputStream.writeInt(byteArray2.length);
            dataOutputStream.write(byteArray2);
            dataOutputStream.writeByte(umv.END_MARKER.ordinal());
        }
        vmv[] vmvVarArrValues = vmv.values();
        int length = vmvVarArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                gww.k(gt5Var, "don't know how to serialize ");
                return;
            }
            vmv vmvVar3 = vmvVarArrValues[i];
            if (vmvVar3.b == ht5VarL) {
                vmvVar = vmvVar3;
                break;
            }
            i++;
        }
        dataOutputStream2.writeByte(vmvVar.ordinal());
        switch (tmv.b[vmvVar.ordinal()]) {
            case 1:
                dataOutputStream2.writeBoolean(((oq5) gt5Var).c);
                break;
            case 3:
                dataOutputStream2.writeInt(((tr5) gt5Var).d);
                dataOutputStream2.writeUTF(((ls5) gt5Var).M());
                break;
            case 4:
                dataOutputStream2.writeLong(((vr5) gt5Var).d);
                dataOutputStream2.writeUTF(((ls5) gt5Var).M());
                break;
            case 5:
                dataOutputStream2.writeDouble(((yq5) gt5Var).d);
                dataOutputStream2.writeUTF(((ls5) gt5Var).M());
                break;
            case 6:
                dataOutputStream2.writeUTF(((dt5) gt5Var).c);
                break;
            case 7:
                ur5Var = (ur5) gt5Var;
                dataOutputStream2.writeInt(ur5Var.size());
                it = ur5Var.iterator();
                while (it.hasNext()) {
                    V(dataOutputStream2, (gt5) it.next(), ((i2) ur5Var).b);
                }
                break;
            case 8:
                ms5Var = (ms5) gt5Var;
                dataOutputStream2.writeInt(ms5Var.size());
                while (r2.hasNext()) {
                    dataOutputStream2.writeUTF((String) entry.getKey());
                    V(dataOutputStream2, (gt5) entry.getValue(), ((i2) ms5Var).b);
                }
                break;
        }
        byte[] byteArray3 = byteArrayOutputStream2.toByteArray();
        dataOutputStream.writeByte(umvVar2.ordinal());
        dataOutputStream.writeInt(byteArray3.length);
        dataOutputStream.write(byteArray3);
        dataOutputStream.writeByte(umv.END_MARKER.ordinal());
    }

    private Object readResolve() throws ObjectStreamException {
        boolean z = this.d;
        gt5 gt5Var = this.c;
        return z ? ((e2) ((ms5) gt5Var)).c : gt5Var;
    }

    @Override // defpackage.i2
    public final i2 D(ecw ecwVar) {
        throw T();
    }

    @Override // defpackage.gt5
    public final Object d() {
        throw T();
    }

    @Override // defpackage.i2, java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        if (obj instanceof wmv) {
            wmv wmvVar = (wmv) obj;
            if (this.d == wmvVar.d && this.c.equals(wmvVar.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.i2, java.util.List, java.util.Collection
    public final int hashCode() {
        return (((this.c.hashCode() + 41) * 41) + (this.d ? 1 : 0)) * 41;
    }

    @Override // defpackage.gt5
    public final ht5 l() {
        throw T();
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        while (true) {
            umv umvVarQ = Q(objectInput);
            if (umvVarQ == umv.END_MARKER) {
                return;
            }
            byte[] bArr = new byte[objectInput.readInt()];
            objectInput.readFully(bArr);
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            if (umvVarQ == umv.ROOT_VALUE) {
                this.c = S(dataInputStream, null);
            } else if (umvVarQ == umv.ROOT_WAS_CONFIG) {
                this.d = dataInputStream.readBoolean();
            }
        }
    }

    @Override // defpackage.i2
    public final String toString() {
        StringBuilder sb = new StringBuilder(wmv.class.getSimpleName());
        sb.append("(value=");
        sb.append(this.c);
        sb.append(",wasConfig=");
        return u.m(")", sb, this.d);
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        if (((i2) this.c).J() != s9t.RESOLVED) {
            throw new NotSerializableException("tried to serialize a value with unresolved substitutions, need to Config#resolve() first, see API docs");
        }
        umv umvVar = umv.ROOT_VALUE;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        V(new DataOutputStream(byteArrayOutputStream), this.c, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        objectOutput.writeByte(umvVar.ordinal());
        objectOutput.writeInt(byteArray.length);
        objectOutput.write(byteArray);
        umv umvVar2 = umv.ROOT_WAS_CONFIG;
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        new DataOutputStream(byteArrayOutputStream2).writeBoolean(this.d);
        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
        objectOutput.writeByte(umvVar2.ordinal());
        objectOutput.writeInt(byteArray2.length);
        objectOutput.write(byteArray2);
        objectOutput.writeByte(umv.END_MARKER.ordinal());
    }
}
