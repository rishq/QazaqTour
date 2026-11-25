package com.alltrails.shared.custom.route.gallery.ui;

import defpackage.wra;
import defpackage.yra;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final a Grid;
    public static final a List;
    public static final /* synthetic */ a[] b;
    public static final /* synthetic */ yra c;

    static {
        a aVar = new a("Grid", 0);
        Grid = aVar;
        a aVar2 = new a("List", 1);
        List = aVar2;
        a[] aVarArr = {aVar, aVar2};
        b = aVarArr;
        c = new yra(aVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) b.clone();
    }
}
