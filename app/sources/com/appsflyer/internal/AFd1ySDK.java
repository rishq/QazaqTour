package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;
import defpackage.byc;
import defpackage.jz4;
import defpackage.luv;
import defpackage.w52;
import defpackage.y9a;
import defpackage.zxc;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class AFd1ySDK implements AFc1cSDK {
    private final AFc1hSDK getMonetizationNetwork;

    public AFd1ySDK(AFc1hSDK aFc1hSDK) {
        aFc1hSDK.getClass();
        this.getMonetizationNetwork = aFc1hSDK;
    }

    @Override // com.appsflyer.internal.AFc1cSDK
    public final String AFAdRevenueData(Throwable th, String str) {
        String str2;
        File file;
        th.getClass();
        str.getClass();
        synchronized (this) {
            try {
                File fileAFAdRevenueData = AFAdRevenueData();
                str2 = null;
                if (fileAFAdRevenueData != null) {
                    file = new File(fileAFAdRevenueData, "6.17.5");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                } else {
                    file = null;
                }
                if (file != null) {
                    try {
                        AFc1aSDK revenue = AFd1sSDK.getRevenue(th, str);
                        String str3 = revenue.getCurrencyIso4217Code;
                        File file2 = new File(file, str3);
                        if (file2.exists()) {
                            AFc1aSDK.Companion companion = AFc1aSDK.INSTANCE;
                            AFc1aSDK mediationNetwork = AFc1aSDK.Companion.getMediationNetwork(zxc.c(file2));
                            if (mediationNetwork != null) {
                                mediationNetwork.AFAdRevenueData++;
                                revenue = mediationNetwork;
                            }
                        }
                        zxc.d(file2, revenue.getMonetizationNetwork());
                        str2 = str3;
                    } catch (Exception e) {
                        AFh1ySDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "Could not cache exception\n " + e.getMessage(), false, 4, null);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str2;
    }

    @Override // com.appsflyer.internal.AFc1cSDK
    public final void getCurrencyIso4217Code(int i, int i2) {
        File[] fileArrListFiles;
        synchronized (this) {
            try {
                File fileAFAdRevenueData = AFAdRevenueData();
                if (fileAFAdRevenueData != null && (fileArrListFiles = fileAFAdRevenueData.listFiles()) != null) {
                    ArrayList<File> arrayList = new ArrayList();
                    for (File file : fileArrListFiles) {
                        String name = file.getName();
                        name.getClass();
                        int mediationNetwork = AFk1xSDK.getMediationNetwork(name);
                        if (i > mediationNetwork || mediationNetwork > i2) {
                            arrayList.add(file);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                    for (File file2 : arrayList) {
                        file2.getClass();
                        arrayList2.add(Boolean.valueOf(byc.h(file2)));
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.appsflyer.internal.AFc1cSDK
    public final int getMediationNetwork() {
        Iterator<T> it = getRevenue().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((AFc1aSDK) it.next()).AFAdRevenueData;
        }
        return i;
    }

    @Override // com.appsflyer.internal.AFc1cSDK
    public final boolean getMonetizationNetwork(String... strArr) {
        boolean zH;
        strArr.getClass();
        synchronized (this) {
            try {
                File fileAFAdRevenueData = AFAdRevenueData();
                zH = true;
                if (fileAFAdRevenueData != null) {
                    if (strArr.length == 0) {
                        AFh1ySDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "delete all exceptions", false, 4, null);
                        zH = byc.h(fileAFAdRevenueData);
                    } else {
                        AFh1ySDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "delete all exceptions except for: ".concat(w52.H(strArr, ", ", null, null, null, 62)), false, 4, null);
                        File[] fileArrListFiles = fileAFAdRevenueData.listFiles();
                        if (fileArrListFiles != null) {
                            ArrayList<File> arrayList = new ArrayList();
                            for (File file : fileArrListFiles) {
                                if (!w52.t(file.getName(), strArr)) {
                                    arrayList.add(file);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                            for (File file2 : arrayList) {
                                file2.getClass();
                                arrayList2.add(Boolean.valueOf(byc.h(file2)));
                            }
                            Set setQ0 = CollectionsKt.Q0(arrayList2);
                            if (setQ0.isEmpty()) {
                                setQ0 = luv.b(Boolean.TRUE);
                            }
                            Set set = setQ0;
                            if (set.size() != 1 || !((Boolean) CollectionsKt.T(set)).booleanValue()) {
                                zH = false;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zH;
    }

    @Override // com.appsflyer.internal.AFc1cSDK
    public final List<AFc1aSDK> getRevenue() {
        List<AFc1aSDK> listR;
        File[] fileArrListFiles;
        ArrayList arrayList;
        synchronized (this) {
            try {
                File fileAFAdRevenueData = AFAdRevenueData();
                listR = null;
                if (fileAFAdRevenueData != null && (fileArrListFiles = fileAFAdRevenueData.listFiles()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (File file : fileArrListFiles) {
                        try {
                            File[] fileArrListFiles2 = file.listFiles();
                            if (fileArrListFiles2 != null) {
                                arrayList = new ArrayList();
                                for (File file2 : fileArrListFiles2) {
                                    AFc1aSDK.Companion companion = AFc1aSDK.INSTANCE;
                                    file2.getClass();
                                    AFc1aSDK mediationNetwork = AFc1aSDK.Companion.getMediationNetwork(zxc.c(file2));
                                    if (mediationNetwork != null) {
                                        arrayList.add(mediationNetwork);
                                    }
                                }
                            } else {
                                arrayList = null;
                            }
                        } catch (Throwable th) {
                            AFh1ySDK.v$default(AFLogger.INSTANCE, AFg1cSDK.EXCEPTION_MANAGER, "Could not get stored exceptions\n " + th.getMessage(), false, 4, null);
                        }
                        if (arrayList != null) {
                            arrayList2.add(arrayList);
                        }
                    }
                    listR = jz4.r(arrayList2);
                }
                if (listR == null) {
                    listR = y9a.b;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return listR;
    }

    @Override // com.appsflyer.internal.AFc1cSDK
    public final boolean getCurrencyIso4217Code() {
        return getMonetizationNetwork(new String[0]);
    }

    private final File AFAdRevenueData() {
        Context context = this.getMonetizationNetwork.getMonetizationNetwork;
        if (context == null) {
            return null;
        }
        File file = new File(context.getFilesDir(), "AFExceptionsCache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }
}
