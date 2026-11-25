package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.common.a;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import com.google.android.gms.measurement.internal.zzae;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzo;
import com.google.android.gms.measurement.internal.zzon;
import io.ktor.http.LinkHeader;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ou60 extends mj60 {
    public final hv60 e;
    public j660 f;
    public volatile Boolean g;
    public final pu60 h;
    public final s5d i;
    public final ArrayList j;
    public final pu60 k;

    public ou60(ln60 ln60Var) {
        super(ln60Var);
        this.j = new ArrayList();
        this.i = new s5d(ln60Var.o);
        this.e = new hv60(this);
        this.h = new pu60(this, ln60Var, (byte) 0);
        this.k = new pu60(this, ln60Var, (byte) 1);
    }

    @Override // defpackage.mj60
    public final boolean a2() {
        return false;
    }

    public final void b2(zzae zzaeVar) {
        boolean zC2;
        S1();
        Y1();
        q860 q860VarP = ((ln60) this.c).p();
        q860VarP.Q1();
        byte[] bArrL2 = qy60.L2(zzaeVar);
        if (bArrL2.length > 131072) {
            q860VarP.j().i.b("Conditional user property too long for local database. Sending directly to service");
            zC2 = false;
        } else {
            zC2 = q860VarP.c2(2, bArrL2);
        }
        boolean z = zC2;
        c2(new sj60(this, n2(true), z, new zzae(zzaeVar), zzaeVar));
    }

    public final void c2(Runnable runnable) {
        S1();
        if (i2()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.j;
        if (arrayList.size() >= 1000) {
            j().h.b("Discarding data. Max runnable queue size reached");
            return;
        }
        arrayList.add(runnable);
        this.k.b(60000L);
        g2();
    }

    public final void d2(AtomicReference atomicReference) {
        S1();
        Y1();
        c2(new c86(this, atomicReference, n2(false), false, (byte) 28));
    }

    /* JADX WARN: Code duplicated, block: B:177:0x02b4 A[Catch: all -> 0x011a, TRY_ENTER, TryCatch #50 {all -> 0x011a, blocks: (B:63:0x0111, B:65:0x0116, B:177:0x02b4, B:179:0x02ba, B:180:0x02bd, B:83:0x014a, B:84:0x014d, B:82:0x0146, B:94:0x0167, B:96:0x017b, B:103:0x0192, B:104:0x0196, B:105:0x0199, B:101:0x018c, B:107:0x019c, B:111:0x01b0, B:123:0x01ce, B:124:0x01d2, B:125:0x01d5, B:121:0x01c8, B:130:0x01de, B:131:0x01ea, B:145:0x0226, B:147:0x0242, B:148:0x024d), top: B:306:0x0111 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:184:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:191:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:193:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:200:0x0309  */
    /* JADX WARN: Code duplicated, block: B:202:0x030e  */
    /* JADX WARN: Code duplicated, block: B:208:0x0320  */
    /* JADX WARN: Code duplicated, block: B:210:0x0325  */
    /* JADX WARN: Code duplicated, block: B:214:0x0339  */
    /* JADX WARN: Code duplicated, block: B:215:0x0342  */
    /* JADX WARN: Code duplicated, block: B:218:0x0347 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:222:0x035c  */
    /* JADX WARN: Code duplicated, block: B:224:0x0368  */
    /* JADX WARN: Code duplicated, block: B:233:0x038f  */
    /* JADX WARN: Code duplicated, block: B:236:0x039a A[Catch: RemoteException -> 0x03d0, TryCatch #19 {RemoteException -> 0x03d0, blocks: (B:234:0x0393, B:236:0x039a, B:238:0x03a9, B:239:0x03b0), top: B:287:0x0393 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x03a9 A[Catch: RemoteException -> 0x03d0, TryCatch #19 {RemoteException -> 0x03d0, blocks: (B:234:0x0393, B:236:0x039a, B:238:0x03a9, B:239:0x03b0), top: B:287:0x0393 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:256:0x040f  */
    /* JADX WARN: Code duplicated, block: B:262:0x0428  */
    /* JADX WARN: Code duplicated, block: B:268:0x043f  */
    /* JADX WARN: Code duplicated, block: B:279:0x042c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x036c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x0415 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x0313 A[SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void e2(j660 j660Var, AbstractSafeParcelable abstractSafeParcelable, zzo zzoVar) throws Throwable {
        ArrayList arrayList;
        int i;
        int i2;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabaseE2;
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2;
        int i3;
        String str;
        String[] strArr;
        int i4;
        zzae zzaeVarCreateFromParcel;
        zzon zzonVarCreateFromParcel;
        int size;
        boolean zE2;
        int size2;
        int i5;
        AbstractSafeParcelable abstractSafeParcelable2;
        boolean z;
        long j;
        long jElapsedRealtime;
        long jCurrentTimeMillis;
        qb60 qb60Var;
        ln60 ln60Var = (ln60) this.c;
        S1();
        Y1();
        int i6 = 100;
        int i7 = 100;
        int i8 = 0;
        while (i8 < 1001 && i7 == i6) {
            ArrayList arrayList2 = new ArrayList();
            q860 q860VarP = ln60Var.p();
            Context context = ln60Var.b;
            vl8 vl8Var = ln60Var.o;
            q860VarP.S1();
            if (q860VarP.f) {
                i = i6;
            } else {
                arrayList = new ArrayList();
                if (((ln60) q860VarP.c).b.getDatabasePath("google_app_measurement_local.db").exists()) {
                    int i9 = 5;
                    i = i6;
                    int i10 = 5;
                    int i11 = 0;
                    while (true) {
                        if (i11 < i9) {
                            try {
                                sQLiteDatabaseE2 = q860VarP.e2();
                                if (sQLiteDatabaseE2 == null) {
                                    try {
                                        try {
                                            try {
                                                q860VarP.f = true;
                                                if (sQLiteDatabaseE2 != null) {
                                                    sQLiteDatabaseE2.close();
                                                }
                                            } catch (SQLiteException e) {
                                                e = e;
                                                cursor = null;
                                                i11 = i11;
                                                if (sQLiteDatabaseE2 != null && sQLiteDatabaseE2.inTransaction()) {
                                                    sQLiteDatabaseE2.endTransaction();
                                                }
                                                q860VarP.j().h.a(e, "Error reading entries from local database");
                                                q860VarP.f = true;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                if (sQLiteDatabaseE2 != null) {
                                                    sQLiteDatabaseE2.close();
                                                }
                                                i8 = i8;
                                                i10 = i10;
                                                i10 = i10;
                                                i8 = i8;
                                                i9 = 5;
                                                i11++;
                                            }
                                        } catch (SQLiteDatabaseLockedException unused) {
                                            sQLiteDatabase = sQLiteDatabaseE2;
                                            cursor = null;
                                            try {
                                                SystemClock.sleep(i10);
                                                i10 += 20;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                if (sQLiteDatabase != null) {
                                                    sQLiteDatabase.close();
                                                }
                                                i8 = i8;
                                                i9 = 5;
                                                i11++;
                                            } catch (Throwable th) {
                                                th = th;
                                                cursor2 = cursor;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                if (sQLiteDatabase != null) {
                                                    sQLiteDatabase.close();
                                                }
                                                throw th;
                                            }
                                        }
                                    } catch (SQLiteFullException e2) {
                                        e = e2;
                                        i10 = i10;
                                        sQLiteDatabase = sQLiteDatabaseE2;
                                        cursorQuery = null;
                                        i11 = i11;
                                        i8 = i8;
                                        try {
                                            q860VarP.j().h.a(e, "Error reading entries from local database");
                                            q860VarP.f = true;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            i10 = i10;
                                            i8 = i8;
                                            i9 = 5;
                                            i11++;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor2 = cursorQuery;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        sQLiteDatabase = sQLiteDatabaseE2;
                                        cursor2 = null;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        throw th;
                                    }
                                } else {
                                    try {
                                        try {
                                            sQLiteDatabaseE2.beginTransaction();
                                            long jB2 = q860.b2(sQLiteDatabaseE2);
                                            long j2 = -1;
                                            if (jB2 != -1) {
                                                i3 = 0;
                                                try {
                                                    try {
                                                        str = "rowid<?";
                                                        strArr = new String[]{String.valueOf(jB2)};
                                                    } catch (SQLiteDatabaseLockedException unused2) {
                                                        sQLiteDatabase = sQLiteDatabaseE2;
                                                        cursor = null;
                                                        SystemClock.sleep(i10);
                                                        i10 += 20;
                                                        if (cursor != null) {
                                                            cursor.close();
                                                        }
                                                        if (sQLiteDatabase != null) {
                                                            sQLiteDatabase.close();
                                                        }
                                                        i8 = i8;
                                                        i9 = 5;
                                                        i11++;
                                                    }
                                                } catch (SQLiteException e3) {
                                                    e = e3;
                                                    cursor = null;
                                                    i11 = i11;
                                                    if (sQLiteDatabaseE2 != null) {
                                                        sQLiteDatabaseE2.endTransaction();
                                                    }
                                                    q860VarP.j().h.a(e, "Error reading entries from local database");
                                                    q860VarP.f = true;
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                    if (sQLiteDatabaseE2 != null) {
                                                        sQLiteDatabaseE2.close();
                                                    }
                                                    i8 = i8;
                                                    i10 = i10;
                                                    i10 = i10;
                                                    i8 = i8;
                                                    i9 = 5;
                                                    i11++;
                                                }
                                            } else {
                                                i3 = 0;
                                                str = null;
                                                strArr = null;
                                            }
                                            try {
                                                cursorQuery = sQLiteDatabaseE2.query("messages", new String[]{"rowid", LinkHeader.Parameters.Type, "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(i));
                                                sQLiteDatabaseE2 = sQLiteDatabaseE2;
                                                while (cursorQuery.moveToNext()) {
                                                    try {
                                                        try {
                                                            try {
                                                                j2 = cursorQuery.getLong(i3);
                                                                try {
                                                                    int i12 = cursorQuery.getInt(1);
                                                                    i11 = i11;
                                                                    try {
                                                                        try {
                                                                            byte[] blob = cursorQuery.getBlob(2);
                                                                            if (i12 == 0) {
                                                                                try {
                                                                                    Parcel parcelObtain = Parcel.obtain();
                                                                                    try {
                                                                                        cursor = cursorQuery;
                                                                                        try {
                                                                                            try {
                                                                                                parcelObtain.unmarshall(blob, 0, blob.length);
                                                                                                parcelObtain.setDataPosition(0);
                                                                                                zzbf zzbfVarCreateFromParcel = zzbf.CREATOR.createFromParcel(parcelObtain);
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            parcelObtain.recycle();
                                                                                                            if (zzbfVarCreateFromParcel != null) {
                                                                                                                arrayList.add(zzbfVarCreateFromParcel);
                                                                                                            }
                                                                                                        } catch (SQLiteFullException e4) {
                                                                                                            e = e4;
                                                                                                            i8 = i8;
                                                                                                            sQLiteDatabase = sQLiteDatabaseE2;
                                                                                                            i10 = i10;
                                                                                                            cursorQuery = cursor;
                                                                                                            q860VarP.j().h.a(e, "Error reading entries from local database");
                                                                                                            q860VarP.f = true;
                                                                                                            if (cursorQuery != null) {
                                                                                                                cursorQuery.close();
                                                                                                            }
                                                                                                            if (sQLiteDatabase != null) {
                                                                                                                sQLiteDatabase.close();
                                                                                                            }
                                                                                                            i10 = i10;
                                                                                                            i8 = i8;
                                                                                                            i9 = 5;
                                                                                                            i11++;
                                                                                                        }
                                                                                                    } catch (Throwable th4) {
                                                                                                        th = th4;
                                                                                                        sQLiteDatabase = sQLiteDatabaseE2;
                                                                                                        cursor2 = cursor;
                                                                                                        if (cursor2 != null) {
                                                                                                            cursor2.close();
                                                                                                        }
                                                                                                        if (sQLiteDatabase != null) {
                                                                                                            sQLiteDatabase.close();
                                                                                                        }
                                                                                                        throw th;
                                                                                                    }
                                                                                                } catch (SQLiteDatabaseLockedException unused3) {
                                                                                                    i8 = i8;
                                                                                                    sQLiteDatabase = sQLiteDatabaseE2;
                                                                                                    i10 = i10;
                                                                                                    SystemClock.sleep(i10);
                                                                                                    i10 += 20;
                                                                                                    if (cursor != null) {
                                                                                                        cursor.close();
                                                                                                    }
                                                                                                    if (sQLiteDatabase != null) {
                                                                                                        sQLiteDatabase.close();
                                                                                                    }
                                                                                                    i8 = i8;
                                                                                                    i9 = 5;
                                                                                                    i11++;
                                                                                                } catch (SQLiteException e5) {
                                                                                                    e = e5;
                                                                                                    if (sQLiteDatabaseE2 != null) {
                                                                                                        sQLiteDatabaseE2.endTransaction();
                                                                                                    }
                                                                                                    q860VarP.j().h.a(e, "Error reading entries from local database");
                                                                                                    q860VarP.f = true;
                                                                                                    if (cursor != null) {
                                                                                                        cursor.close();
                                                                                                    }
                                                                                                    if (sQLiteDatabaseE2 != null) {
                                                                                                        sQLiteDatabaseE2.close();
                                                                                                    }
                                                                                                    i8 = i8;
                                                                                                    i10 = i10;
                                                                                                    i10 = i10;
                                                                                                    i8 = i8;
                                                                                                    i9 = 5;
                                                                                                    i11++;
                                                                                                }
                                                                                            } catch (Throwable th5) {
                                                                                                th = th5;
                                                                                                parcelObtain.recycle();
                                                                                                throw th;
                                                                                            }
                                                                                        } catch (SafeParcelReader$ParseException unused4) {
                                                                                            q860VarP.j().h.b("Failed to load event from local database");
                                                                                            parcelObtain.recycle();
                                                                                        }
                                                                                    } catch (SafeParcelReader$ParseException unused5) {
                                                                                        cursor = cursorQuery;
                                                                                    } catch (Throwable th6) {
                                                                                        th = th6;
                                                                                    }
                                                                                } catch (SQLiteFullException e6) {
                                                                                    e = e6;
                                                                                    i8 = i8;
                                                                                    sQLiteDatabase = sQLiteDatabaseE2;
                                                                                    i10 = i10;
                                                                                    q860VarP.j().h.a(e, "Error reading entries from local database");
                                                                                    q860VarP.f = true;
                                                                                    if (cursorQuery != null) {
                                                                                        cursorQuery.close();
                                                                                    }
                                                                                    if (sQLiteDatabase != null) {
                                                                                        sQLiteDatabase.close();
                                                                                    }
                                                                                    i10 = i10;
                                                                                    i8 = i8;
                                                                                    i9 = 5;
                                                                                    i11++;
                                                                                }
                                                                            } else {
                                                                                cursor = cursorQuery;
                                                                                if (i12 == 1) {
                                                                                    Parcel parcelObtain2 = Parcel.obtain();
                                                                                    try {
                                                                                        try {
                                                                                            parcelObtain2.unmarshall(blob, 0, blob.length);
                                                                                            parcelObtain2.setDataPosition(0);
                                                                                            zzonVarCreateFromParcel = zzon.CREATOR.createFromParcel(parcelObtain2);
                                                                                            parcelObtain2.recycle();
                                                                                        } catch (SafeParcelReader$ParseException unused6) {
                                                                                            q860VarP.j().h.b("Failed to load user property from local database");
                                                                                            parcelObtain2.recycle();
                                                                                            zzonVarCreateFromParcel = null;
                                                                                        }
                                                                                        if (zzonVarCreateFromParcel != null) {
                                                                                            arrayList.add(zzonVarCreateFromParcel);
                                                                                        }
                                                                                    } catch (Throwable th7) {
                                                                                        parcelObtain2.recycle();
                                                                                        throw th7;
                                                                                    }
                                                                                } else if (i12 == 2) {
                                                                                    try {
                                                                                        Parcel parcelObtain3 = Parcel.obtain();
                                                                                        try {
                                                                                            i4 = 0;
                                                                                            try {
                                                                                                try {
                                                                                                    parcelObtain3.unmarshall(blob, 0, blob.length);
                                                                                                    parcelObtain3.setDataPosition(0);
                                                                                                    zzaeVarCreateFromParcel = zzae.CREATOR.createFromParcel(parcelObtain3);
                                                                                                    try {
                                                                                                        parcelObtain3.recycle();
                                                                                                        if (zzaeVarCreateFromParcel != null) {
                                                                                                            arrayList.add(zzaeVarCreateFromParcel);
                                                                                                        }
                                                                                                    } catch (SQLiteDatabaseLockedException unused7) {
                                                                                                        i8 = i8;
                                                                                                        sQLiteDatabase = sQLiteDatabaseE2;
                                                                                                        i10 = i10;
                                                                                                        SystemClock.sleep(i10);
                                                                                                        i10 += 20;
                                                                                                        if (cursor != null) {
                                                                                                            cursor.close();
                                                                                                        }
                                                                                                        if (sQLiteDatabase != null) {
                                                                                                            sQLiteDatabase.close();
                                                                                                        }
                                                                                                        i8 = i8;
                                                                                                        i9 = 5;
                                                                                                        i11++;
                                                                                                    } catch (SQLiteException e7) {
                                                                                                        e = e7;
                                                                                                        if (sQLiteDatabaseE2 != null) {
                                                                                                            sQLiteDatabaseE2.endTransaction();
                                                                                                        }
                                                                                                        q860VarP.j().h.a(e, "Error reading entries from local database");
                                                                                                        q860VarP.f = true;
                                                                                                        if (cursor != null) {
                                                                                                            cursor.close();
                                                                                                        }
                                                                                                        if (sQLiteDatabaseE2 != null) {
                                                                                                            sQLiteDatabaseE2.close();
                                                                                                        }
                                                                                                        i8 = i8;
                                                                                                        i10 = i10;
                                                                                                        i10 = i10;
                                                                                                        i8 = i8;
                                                                                                        i9 = 5;
                                                                                                        i11++;
                                                                                                    }
                                                                                                } catch (Throwable th8) {
                                                                                                    th = th8;
                                                                                                    parcelObtain3.recycle();
                                                                                                    throw th;
                                                                                                }
                                                                                            } catch (SafeParcelReader$ParseException unused8) {
                                                                                                q860VarP.j().h.b("Failed to load conditional user property from local database");
                                                                                                parcelObtain3.recycle();
                                                                                                zzaeVarCreateFromParcel = null;
                                                                                            }
                                                                                        } catch (SafeParcelReader$ParseException unused9) {
                                                                                            i4 = 0;
                                                                                        } catch (Throwable th9) {
                                                                                            th = th9;
                                                                                        }
                                                                                    } catch (SQLiteFullException e8) {
                                                                                        e = e8;
                                                                                        i8 = i8;
                                                                                        sQLiteDatabase = sQLiteDatabaseE2;
                                                                                        i10 = i10;
                                                                                        cursorQuery = cursor;
                                                                                        q860VarP.j().h.a(e, "Error reading entries from local database");
                                                                                        q860VarP.f = true;
                                                                                        if (cursorQuery != null) {
                                                                                            cursorQuery.close();
                                                                                        }
                                                                                        if (sQLiteDatabase != null) {
                                                                                            sQLiteDatabase.close();
                                                                                        }
                                                                                        i10 = i10;
                                                                                        i8 = i8;
                                                                                        i9 = 5;
                                                                                        i11++;
                                                                                    }
                                                                                } else {
                                                                                    i4 = 0;
                                                                                    if (i12 == 3) {
                                                                                        q860VarP.j().k.b("Skipping app launch break");
                                                                                    } else {
                                                                                        q860VarP.j().h.b("Unknown record type in local database");
                                                                                    }
                                                                                }
                                                                                i3 = i4;
                                                                                i11 = i11;
                                                                                cursorQuery = cursor;
                                                                            }
                                                                            i4 = 0;
                                                                            i3 = i4;
                                                                            i11 = i11;
                                                                            cursorQuery = cursor;
                                                                        } catch (SQLiteFullException e9) {
                                                                            e = e9;
                                                                            cursor = cursorQuery;
                                                                            i8 = i8;
                                                                            sQLiteDatabase = sQLiteDatabaseE2;
                                                                            i10 = i10;
                                                                            cursorQuery = cursor;
                                                                            q860VarP.j().h.a(e, "Error reading entries from local database");
                                                                            q860VarP.f = true;
                                                                            if (cursorQuery != null) {
                                                                                cursorQuery.close();
                                                                            }
                                                                            if (sQLiteDatabase != null) {
                                                                                sQLiteDatabase.close();
                                                                            }
                                                                            i10 = i10;
                                                                            i8 = i8;
                                                                            i9 = 5;
                                                                            i11++;
                                                                        }
                                                                    } catch (SQLiteDatabaseLockedException unused10) {
                                                                        cursor = cursorQuery;
                                                                        i8 = i8;
                                                                        sQLiteDatabase = sQLiteDatabaseE2;
                                                                        i10 = i10;
                                                                        SystemClock.sleep(i10);
                                                                        i10 += 20;
                                                                        if (cursor != null) {
                                                                            cursor.close();
                                                                        }
                                                                        if (sQLiteDatabase != null) {
                                                                            sQLiteDatabase.close();
                                                                        }
                                                                        i8 = i8;
                                                                        i9 = 5;
                                                                        i11++;
                                                                    } catch (SQLiteException e10) {
                                                                        e = e10;
                                                                        cursor = cursorQuery;
                                                                        if (sQLiteDatabaseE2 != null) {
                                                                            sQLiteDatabaseE2.endTransaction();
                                                                        }
                                                                        q860VarP.j().h.a(e, "Error reading entries from local database");
                                                                        q860VarP.f = true;
                                                                        if (cursor != null) {
                                                                            cursor.close();
                                                                        }
                                                                        if (sQLiteDatabaseE2 != null) {
                                                                            sQLiteDatabaseE2.close();
                                                                        }
                                                                        i8 = i8;
                                                                        i10 = i10;
                                                                        i10 = i10;
                                                                        i8 = i8;
                                                                        i9 = 5;
                                                                        i11++;
                                                                    }
                                                                } catch (SQLiteDatabaseLockedException unused11) {
                                                                    i11 = i11;
                                                                } catch (SQLiteFullException e11) {
                                                                    e = e11;
                                                                    i11 = i11;
                                                                } catch (SQLiteException e12) {
                                                                    e = e12;
                                                                    i11 = i11;
                                                                }
                                                            } catch (SQLiteDatabaseLockedException unused12) {
                                                                i11 = i11;
                                                                cursor = cursorQuery;
                                                            } catch (SQLiteFullException e13) {
                                                                e = e13;
                                                                i11 = i11;
                                                                cursor = cursorQuery;
                                                            } catch (SQLiteException e14) {
                                                                e = e14;
                                                                i11 = i11;
                                                                cursor = cursorQuery;
                                                            }
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                            cursor = cursorQuery;
                                                        }
                                                    } catch (SQLiteDatabaseLockedException unused13) {
                                                        i11 = i11;
                                                        cursor = cursorQuery;
                                                    } catch (SQLiteFullException e15) {
                                                        e = e15;
                                                        i11 = i11;
                                                        cursor = cursorQuery;
                                                    } catch (SQLiteException e16) {
                                                        e = e16;
                                                        i11 = i11;
                                                        cursor = cursorQuery;
                                                    }
                                                }
                                                Cursor cursor3 = cursorQuery;
                                                if (sQLiteDatabaseE2.delete("messages", "rowid <= ?", new String[]{Long.toString(j2)}) < arrayList.size()) {
                                                    q860VarP.j().h.b("Fewer entries removed from local database than expected");
                                                }
                                                sQLiteDatabaseE2.setTransactionSuccessful();
                                                sQLiteDatabaseE2.endTransaction();
                                                cursor3.close();
                                                sQLiteDatabaseE2.close();
                                            } catch (SQLiteFullException e17) {
                                                e = e17;
                                                sQLiteDatabase = sQLiteDatabaseE2;
                                                cursorQuery = null;
                                                q860VarP.j().h.a(e, "Error reading entries from local database");
                                                q860VarP.f = true;
                                                if (cursorQuery != null) {
                                                    cursorQuery.close();
                                                }
                                                if (sQLiteDatabase != null) {
                                                    sQLiteDatabase.close();
                                                }
                                                i10 = i10;
                                                i8 = i8;
                                                i9 = 5;
                                                i11++;
                                            } catch (SQLiteException e18) {
                                                e = e18;
                                                cursor = null;
                                                if (sQLiteDatabaseE2 != null) {
                                                    sQLiteDatabaseE2.endTransaction();
                                                }
                                                q860VarP.j().h.a(e, "Error reading entries from local database");
                                                q860VarP.f = true;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                if (sQLiteDatabaseE2 != null) {
                                                    sQLiteDatabaseE2.close();
                                                }
                                                i8 = i8;
                                                i10 = i10;
                                                i10 = i10;
                                                i8 = i8;
                                                i9 = 5;
                                                i11++;
                                            }
                                        } catch (Throwable th11) {
                                            th = th11;
                                            sQLiteDatabase = sQLiteDatabaseE2;
                                            cursor2 = null;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteFullException e19) {
                                        e = e19;
                                    } catch (SQLiteException e20) {
                                        e = e20;
                                    }
                                }
                            } catch (SQLiteDatabaseLockedException unused14) {
                                sQLiteDatabase = null;
                            } catch (SQLiteFullException e21) {
                                e = e21;
                                sQLiteDatabase = null;
                            } catch (SQLiteException e22) {
                                e = e22;
                                sQLiteDatabaseE2 = null;
                            } catch (Throwable th12) {
                                th = th12;
                                sQLiteDatabase = null;
                            }
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.close();
                            }
                            throw th;
                        }
                        i2 = i8;
                        q860VarP.j().k.b("Failed to read events from database in reasonable time");
                        arrayList = null;
                        if (arrayList != null) {
                            arrayList2.addAll(arrayList);
                            size = arrayList.size();
                        } else {
                            size = 0;
                        }
                        int i13 = i;
                        if (abstractSafeParcelable != null && size < i13) {
                            arrayList2.add(abstractSafeParcelable);
                        }
                        zE2 = ln60Var.h.e2(null, se40.D0);
                        size2 = arrayList2.size();
                        i5 = 0;
                        while (i5 < size2) {
                            int i14 = i5 + 1;
                            abstractSafeParcelable2 = (AbstractSafeParcelable) arrayList2.get(i5);
                            if (abstractSafeParcelable2 instanceof zzbf) {
                                if (zE2) {
                                    try {
                                        vl8Var.getClass();
                                        jCurrentTimeMillis = System.currentTimeMillis();
                                        try {
                                            vl8Var.getClass();
                                            jElapsedRealtime = SystemClock.elapsedRealtime();
                                            j = jCurrentTimeMillis;
                                        } catch (RemoteException e23) {
                                            e = e23;
                                            z = zE2;
                                            jElapsedRealtime = 0;
                                            j = jCurrentTimeMillis;
                                            j().h.a(e, "Failed to send event to the service");
                                            if (!z) {
                                            }
                                            i5 = i14;
                                            zE2 = z;
                                        }
                                    } catch (RemoteException e24) {
                                        e = e24;
                                        z = zE2;
                                        j = 0;
                                        jElapsedRealtime = 0;
                                    }
                                } else {
                                    j = 0;
                                    jElapsedRealtime = 0;
                                }
                                try {
                                    j660Var.U3((zzbf) abstractSafeParcelable2, zzoVar);
                                    if (zE2) {
                                        j().p.b("Logging telemetry for logEvent from database");
                                        qb60Var = qb60.d;
                                        if (qb60Var == null) {
                                            qb60Var = new qb60(context, ln60Var);
                                            qb60.d = qb60Var;
                                        }
                                        qb60 qb60Var2 = qb60Var;
                                        vl8Var.getClass();
                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                        vl8Var.getClass();
                                        z = zE2;
                                        try {
                                            qb60Var2.a(j, 0, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis2);
                                        } catch (RemoteException e25) {
                                            e = e25;
                                            j().h.a(e, "Failed to send event to the service");
                                            if (!z && j != 0) {
                                                qb60 qb60Var3 = qb60.d;
                                                if (qb60Var3 == null) {
                                                    qb60Var3 = new qb60(context, ln60Var);
                                                    qb60.d = qb60Var3;
                                                }
                                                vl8Var.getClass();
                                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                                vl8Var.getClass();
                                                qb60Var3.a(j, 13, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis3);
                                            }
                                        }
                                    } else {
                                        z = zE2;
                                    }
                                } catch (RemoteException e26) {
                                    e = e26;
                                    z = zE2;
                                }
                            } else {
                                z = zE2;
                                if (abstractSafeParcelable2 instanceof zzon) {
                                    try {
                                        j660Var.I0((zzon) abstractSafeParcelable2, zzoVar);
                                    } catch (RemoteException e27) {
                                        j().h.a(e27, "Failed to send user property to the service");
                                    }
                                } else if (abstractSafeParcelable2 instanceof zzae) {
                                    try {
                                        j660Var.O2((zzae) abstractSafeParcelable2, zzoVar);
                                    } catch (RemoteException e28) {
                                        j().h.a(e28, "Failed to send conditional user property to the service");
                                    }
                                } else {
                                    j().h.b("Discarding data. Unrecognized parcel type.");
                                }
                            }
                            i5 = i14;
                            zE2 = z;
                        }
                        i8 = i2 + 1;
                        i6 = 100;
                        i7 = size;
                        i8 = i8;
                        i9 = 5;
                        i11++;
                    }
                } else {
                    i = i6;
                }
                i2 = i8;
                if (arrayList != null) {
                    arrayList2.addAll(arrayList);
                    size = arrayList.size();
                } else {
                    size = 0;
                }
                int i15 = i;
                if (abstractSafeParcelable != null) {
                    arrayList2.add(abstractSafeParcelable);
                }
                zE2 = ln60Var.h.e2(null, se40.D0);
                size2 = arrayList2.size();
                i5 = 0;
                while (i5 < size2) {
                    int i16 = i5 + 1;
                    abstractSafeParcelable2 = (AbstractSafeParcelable) arrayList2.get(i5);
                    if (abstractSafeParcelable2 instanceof zzbf) {
                        if (zE2) {
                            vl8Var.getClass();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            vl8Var.getClass();
                            jElapsedRealtime = SystemClock.elapsedRealtime();
                            j = jCurrentTimeMillis;
                        } else {
                            j = 0;
                            jElapsedRealtime = 0;
                        }
                        j660Var.U3((zzbf) abstractSafeParcelable2, zzoVar);
                        if (zE2) {
                            j().p.b("Logging telemetry for logEvent from database");
                            qb60Var = qb60.d;
                            if (qb60Var == null) {
                                qb60Var = new qb60(context, ln60Var);
                                qb60.d = qb60Var;
                            }
                            qb60 qb60Var4 = qb60Var;
                            vl8Var.getClass();
                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                            vl8Var.getClass();
                            z = zE2;
                            qb60Var4.a(j, 0, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis4);
                        } else {
                            z = zE2;
                        }
                    } else {
                        z = zE2;
                        if (abstractSafeParcelable2 instanceof zzon) {
                            j660Var.I0((zzon) abstractSafeParcelable2, zzoVar);
                        } else if (abstractSafeParcelable2 instanceof zzae) {
                            j660Var.O2((zzae) abstractSafeParcelable2, zzoVar);
                        } else {
                            j().h.b("Discarding data. Unrecognized parcel type.");
                        }
                    }
                    i5 = i16;
                    zE2 = z;
                }
                i8 = i2 + 1;
                i6 = 100;
                i7 = size;
            }
            i2 = i8;
            arrayList = null;
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
                size = arrayList.size();
            } else {
                size = 0;
            }
            int i17 = i;
            if (abstractSafeParcelable != null) {
                arrayList2.add(abstractSafeParcelable);
            }
            zE2 = ln60Var.h.e2(null, se40.D0);
            size2 = arrayList2.size();
            i5 = 0;
            while (i5 < size2) {
                int i18 = i5 + 1;
                abstractSafeParcelable2 = (AbstractSafeParcelable) arrayList2.get(i5);
                if (abstractSafeParcelable2 instanceof zzbf) {
                    if (zE2) {
                        vl8Var.getClass();
                        jCurrentTimeMillis = System.currentTimeMillis();
                        vl8Var.getClass();
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                        j = jCurrentTimeMillis;
                    } else {
                        j = 0;
                        jElapsedRealtime = 0;
                    }
                    j660Var.U3((zzbf) abstractSafeParcelable2, zzoVar);
                    if (zE2) {
                        j().p.b("Logging telemetry for logEvent from database");
                        qb60Var = qb60.d;
                        if (qb60Var == null) {
                            qb60Var = new qb60(context, ln60Var);
                            qb60.d = qb60Var;
                        }
                        qb60 qb60Var5 = qb60Var;
                        vl8Var.getClass();
                        long jCurrentTimeMillis5 = System.currentTimeMillis();
                        vl8Var.getClass();
                        z = zE2;
                        qb60Var5.a(j, 0, (int) (SystemClock.elapsedRealtime() - jElapsedRealtime), jCurrentTimeMillis5);
                    } else {
                        z = zE2;
                    }
                } else {
                    z = zE2;
                    if (abstractSafeParcelable2 instanceof zzon) {
                        j660Var.I0((zzon) abstractSafeParcelable2, zzoVar);
                    } else if (abstractSafeParcelable2 instanceof zzae) {
                        j660Var.O2((zzae) abstractSafeParcelable2, zzoVar);
                    } else {
                        j().h.b("Discarding data. Unrecognized parcel type.");
                    }
                }
                i5 = i18;
                zE2 = z;
            }
            i8 = i2 + 1;
            i6 = 100;
            i7 = size;
        }
    }

    public final void f2(boolean z) {
        S1();
        Y1();
        iw60.a();
        ln60 ln60Var = (ln60) this.c;
        if (!ln60Var.h.e2(null, se40.W0) && z) {
            ln60Var.p().k0();
        }
        if (j2()) {
            c2(new l650(this, n2(false), false, (byte) 18));
        }
    }

    public final void g2() {
        S1();
        Y1();
        if (i2()) {
            return;
        }
        if (k2()) {
            hv60 hv60Var = this.e;
            hv60Var.d.S1();
            Context context = ((ln60) hv60Var.d.c).b;
            synchronized (hv60Var) {
                try {
                    if (hv60Var.b) {
                        hv60Var.d.j().p.b("Connection attempt already in progress");
                        return;
                    }
                    if (hv60Var.c != null && (hv60Var.c.isConnecting() || hv60Var.c.isConnected())) {
                        hv60Var.d.j().p.b("Already awaiting connection attempt");
                        return;
                    }
                    hv60Var.c = new ha60(93, hv60Var, hv60Var, context, Looper.getMainLooper());
                    hv60Var.d.j().p.b("Connecting to remote service");
                    hv60Var.b = true;
                    cn1.x(hv60Var.c);
                    hv60Var.c.checkAvailabilityAndConnect();
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (((ln60) this.c).h.h2()) {
            return;
        }
        List<ResolveInfo> listQueryIntentServices = ((ln60) this.c).b.getPackageManager().queryIntentServices(new Intent().setClassName(((ln60) this.c).b, "com.google.android.gms.measurement.AppMeasurementService"), AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            j().h.b("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(((ln60) this.c).b, "com.google.android.gms.measurement.AppMeasurementService"));
        hv60 hv60Var2 = this.e;
        hv60Var2.d.S1();
        Context context2 = ((ln60) hv60Var2.d.c).b;
        d36 d36VarB = d36.b();
        synchronized (hv60Var2) {
            try {
                boolean z = hv60Var2.b;
                ou60 ou60Var = hv60Var2.d;
                if (z) {
                    ou60Var.j().p.b("Connection attempt already in progress");
                    return;
                }
                ou60Var.j().p.b("Using local app measurement service");
                hv60Var2.b = true;
                d36VarB.a(context2, intent, hv60Var2.d.e, 129);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h2() {
        S1();
        Y1();
        hv60 hv60Var = this.e;
        if (hv60Var.c != null && (hv60Var.c.isConnected() || hv60Var.c.isConnecting())) {
            hv60Var.c.disconnect();
        }
        hv60Var.c = null;
        try {
            d36.b().c(((ln60) this.c).b, this.e);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f = null;
    }

    public final boolean i2() {
        S1();
        Y1();
        return this.f != null;
    }

    public final boolean j2() {
        S1();
        Y1();
        return !k2() || Q1().f() >= ((Integer) se40.s0.a(null)).intValue();
    }

    public final boolean k2() {
        boolean z;
        S1();
        Y1();
        if (this.g == null) {
            S1();
            Y1();
            uj60 uj60VarK1 = K1();
            uj60VarK1.S1();
            boolean z2 = false;
            Boolean boolValueOf = !uj60VarK1.c2().contains("use_service") ? null : Boolean.valueOf(uj60VarK1.c2().getBoolean("use_service", false));
            boolean z3 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                e960 e960VarO = ((ln60) this.c).o();
                e960VarO.Y1();
                if (e960VarO.m == 1) {
                    z = true;
                } else {
                    j().p.b("Checking service availability");
                    int iIsGooglePlayServicesAvailable = a.getInstance().isGooglePlayServicesAvailable(((ln60) Q1().c).b, 12451000);
                    if (iIsGooglePlayServicesAvailable != 0) {
                        if (iIsGooglePlayServicesAvailable == 1) {
                            j().p.b("Service missing");
                        } else if (iIsGooglePlayServicesAvailable != 2) {
                            if (iIsGooglePlayServicesAvailable == 3) {
                                j().k.b("Service disabled");
                            } else if (iIsGooglePlayServicesAvailable == 9) {
                                j().k.b("Service invalid");
                            } else if (iIsGooglePlayServicesAvailable != 18) {
                                j().k.a(Integer.valueOf(iIsGooglePlayServicesAvailable), "Unexpected service status");
                            } else {
                                j().k.b("Service updating");
                            }
                            z = false;
                            z3 = false;
                        } else {
                            j().o.b("Service container out of date");
                            if (Q1().f() >= 17443) {
                                z3 = boolValueOf == null;
                                z = false;
                            }
                        }
                        z = true;
                        z3 = false;
                    } else {
                        j().p.b("Service available");
                    }
                    z = true;
                }
                if (z3 || !((ln60) this.c).h.h2()) {
                    z2 = z;
                } else {
                    j().h.b("No way to upload. Consider using the full version of Analytics");
                }
                if (z2) {
                    uj60 uj60VarK2 = K1();
                    uj60VarK2.S1();
                    SharedPreferences.Editor editorEdit = uj60VarK2.c2().edit();
                    editorEdit.putBoolean("use_service", z3);
                    editorEdit.apply();
                }
            }
            this.g = Boolean.valueOf(z3);
        }
        return this.g.booleanValue();
    }

    public final void l2() {
        S1();
        vd60 vd60Var = j().p;
        ArrayList arrayList = this.j;
        vd60Var.a(Integer.valueOf(arrayList.size()), "Processing queued up service tasks");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e) {
                j().h.a(e, "Task exception while flushing queue");
            }
        }
        arrayList.clear();
        this.k.a();
    }

    public final void m2() {
        S1();
        s5d s5dVar = this.i;
        s5dVar.getClass();
        s5dVar.b = SystemClock.elapsedRealtime();
        this.h.b(((Long) se40.L.a(null)).longValue());
    }

    /* JADX WARN: Failed to calculate best type for var: r24v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v0 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r24v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v0 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r24v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v1 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r24v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v2 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v0 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public final com.google.android.gms.measurement.internal.zzo n2(boolean r47) {
        /*
            Method dump skipped, instruction units count: 931
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ou60.n2(boolean):com.google.android.gms.measurement.internal.zzo");
    }
}
