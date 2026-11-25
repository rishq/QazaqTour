package defpackage;

import java.util.LinkedHashMap;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'CRASH' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vsx {
    public static final vsx ATTACHMENT;
    public static final vsx BLOB;
    public static final vsx CRASH;
    public static final usx Companion;
    public static final vsx LOG;
    public static final vsx SESSION;
    public static final LinkedHashMap e;
    public static final /* synthetic */ vsx[] f;
    public static final /* synthetic */ yra g;
    public final egh b;
    public final String c;
    public final lba d;

    static {
        isa.Companion.getClass();
        egh eghVar = isa.g;
        eghVar.getClass();
        lba lbaVar = lba.LOGS;
        vsx vsxVar = new vsx("CRASH", 0, eghVar, "p1", lbaVar);
        CRASH = vsxVar;
        egh eghVar2 = isa.f;
        eghVar2.getClass();
        vsx vsxVar2 = new vsx("SESSION", 1, eghVar2, "p3", lba.SESSIONS);
        SESSION = vsxVar2;
        vsx vsxVar3 = new vsx("ATTACHMENT", 2, null, "p4", lba.ATTACHMENTS);
        ATTACHMENT = vsxVar3;
        vsx vsxVar4 = new vsx("LOG", 3, eghVar, "p5", lbaVar);
        LOG = vsxVar4;
        vsx vsxVar5 = new vsx("BLOB", 4, eghVar, "p7", lbaVar);
        BLOB = vsxVar5;
        vsx[] vsxVarArr = {vsxVar, vsxVar2, vsxVar3, vsxVar4, vsxVar5};
        f = vsxVarArr;
        g = new yra(vsxVarArr);
        Companion = new usx();
        wra entries = getEntries();
        int iA = rjk.a(jz4.q(10, entries));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj : entries) {
            linkedHashMap.put(((vsx) obj).c, obj);
        }
        e = linkedHashMap;
    }

    public vsx(String str, int i, egh eghVar, String str2, lba lbaVar) {
        super(str, i);
        this.b = eghVar;
        this.c = str2;
        this.d = lbaVar;
    }

    public static wra getEntries() {
        return g;
    }

    public static vsx valueOf(String str) {
        return (vsx) Enum.valueOf(vsx.class, str);
    }

    public static vsx[] values() {
        return (vsx[]) f.clone();
    }

    public final lba getEndpoint() {
        return this.d;
    }

    public final egh getEnvelopeSerializer() {
        return this.b;
    }

    public final String getPriority() {
        return this.c;
    }
}
