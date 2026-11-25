package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mob {
    public static final mob Ada;
    public static final mob Dogs;
    public static final mob Kids;
    public static final mob PartiallyPaved;
    public static final mob Paved;
    public static final mob Strollers;
    public static final /* synthetic */ mob[] b;
    public static final /* synthetic */ yra c;

    static {
        mob mobVar = new mob("Dogs", 0);
        Dogs = mobVar;
        mob mobVar2 = new mob("Kids", 1);
        Kids = mobVar2;
        mob mobVar3 = new mob("Ada", 2);
        Ada = mobVar3;
        mob mobVar4 = new mob("Strollers", 3);
        Strollers = mobVar4;
        mob mobVar5 = new mob("Paved", 4);
        Paved = mobVar5;
        mob mobVar6 = new mob("PartiallyPaved", 5);
        PartiallyPaved = mobVar6;
        mob[] mobVarArr = {mobVar, mobVar2, mobVar3, mobVar4, mobVar5, mobVar6};
        b = mobVarArr;
        c = new yra(mobVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static mob valueOf(String str) {
        return (mob) Enum.valueOf(mob.class, str);
    }

    public static mob[] values() {
        return (mob[]) b.clone();
    }
}
