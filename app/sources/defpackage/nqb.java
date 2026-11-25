package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nqb {
    public static final nqb Area;
    public static final nqb City;
    public static final nqb Country;
    public static final nqb Poi;
    public static final nqb State;
    public static final /* synthetic */ nqb[] b;
    public static final /* synthetic */ yra c;

    static {
        nqb nqbVar = new nqb("City", 0);
        City = nqbVar;
        nqb nqbVar2 = new nqb("State", 1);
        State = nqbVar2;
        nqb nqbVar3 = new nqb("Country", 2);
        Country = nqbVar3;
        nqb nqbVar4 = new nqb("Area", 3);
        Area = nqbVar4;
        nqb nqbVar5 = new nqb("Poi", 4);
        Poi = nqbVar5;
        nqb[] nqbVarArr = {nqbVar, nqbVar2, nqbVar3, nqbVar4, nqbVar5};
        b = nqbVarArr;
        c = new yra(nqbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static nqb valueOf(String str) {
        return (nqb) Enum.valueOf(nqb.class, str);
    }

    public static nqb[] values() {
        return (nqb[]) b.clone();
    }
}
