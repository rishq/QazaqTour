package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.alltrails.alltrails.ui.connections.ConnectionsListFragment;
import com.alltrails.alltrails.ui.content.ListId;
import com.alltrails.alltrails.ui.list.createactivity.CreateListFragment;
import com.alltrails.cmty.collab.lists.ui.ListLeaveArguments;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.coroutines.g;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fv5 implements gza, rwc, abt, m3w, f910, g {
    public static imk c(int i) {
        int i2 = i * i;
        double[] dArr = new double[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            dArr[i3] = i3 / i == i3 % i ? 1.0d : 0.0d;
        }
        return new imk(i, i, dArr);
    }

    public static ConnectionsListFragment d(g46 g46Var) {
        g46Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putSerializable("connection list config", g46Var);
        ConnectionsListFragment connectionsListFragment = new ConnectionsListFragment();
        connectionsListFragment.setArguments(bundle);
        return connectionsListFragment;
    }

    public static CreateListFragment i(ListId listId, tt6 tt6Var, fu6 fu6Var, ck0 ck0Var, ListLeaveArguments listLeaveArguments) {
        fu6Var.getClass();
        Bundle bundleX = ut3.X(new Pair("existing list remote id key", Long.valueOf(listId.b)), new Pair("existing list local id key", Long.valueOf(listId.c)), new Pair("create list mode", tt6Var), new Pair("creation screen", ck0Var));
        bundleX.putInt("CreateListActivity.Keys.StartFocus", fu6Var.ordinal());
        bundleX.putParcelable("CreateListActivity.Keys.ListLeaveArguments", listLeaveArguments);
        CreateListFragment createListFragment = new CreateListFragment();
        createListFragment.setArguments(bundleX);
        return createListFragment;
    }

    public static ArrayList j(List list) {
        r0d p0dVar;
        List<bit> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (bit bitVar : list2) {
            if (bitVar != null) {
                if (bitVar instanceof xht) {
                    xht xhtVar = (xht) bitVar;
                    apy apyVarF = dpy.f(xhtVar.getTitle());
                    String uid = xhtVar.getUid();
                    boolean zA = xhtVar.a();
                    List<wht> options = xhtVar.getOptions();
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, options));
                    for (wht whtVar : options) {
                        arrayList2.add(new syc(dpy.f(whtVar.b), whtVar.a, whtVar.c));
                    }
                    p0dVar = new o0d(apyVarF, uid, arrayList2, zA);
                } else if (bitVar instanceof ait) {
                    ait aitVar = (ait) bitVar;
                    p0dVar = new q0d(dpy.f(aitVar.a), aitVar.b);
                } else if (bitVar instanceof zht) {
                    zht zhtVar = (zht) bitVar;
                    apy apyVarF2 = dpy.f(zhtVar.b);
                    String str = zhtVar.a;
                    List<yht> list3 = zhtVar.c;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
                    for (yht yhtVar : list3) {
                        arrayList3.add(new syc(dpy.f(yhtVar.b), yhtVar.a, yhtVar.c));
                    }
                    p0dVar = new p0d(apyVarF2, str, arrayList3);
                }
                arrayList.add(p0dVar);
            }
            k530.a();
            return null;
        }
        return arrayList;
    }

    public static imk k(int i, int i2) {
        if (i < 1 || i2 < 1) {
            k530.l("Matrix.zeros: n, m must be positive integers");
            return null;
        }
        int i3 = i * i2;
        double[] dArr = new double[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            dArr[i4] = 0.0d;
        }
        return new imk(i, i2, dArr);
    }

    @Override // defpackage.rwc
    public Class a() {
        return ParcelFileDescriptor.class;
    }

    @Override // defpackage.rwc
    public void close(Object obj) throws IOException {
        ((ParcelFileDescriptor) obj).close();
    }

    @Override // defpackage.m3w
    public void f(Uri uri, hi6 hi6Var, Context context, String str) {
        uri.getClass();
        hi6Var.getClass();
        context.getClass();
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(hi6Var.getMimeType());
        intent.putExtra("android.intent.extra.STREAM", uri);
        if (str != null) {
            intent.putExtra("android.intent.extra.TEXT", str);
        }
        intent.setPackage("com.instagram.android");
        context.startActivity(Intent.createChooser(intent, null));
    }

    @Override // defpackage.abt
    public iat g(iat iatVar, bbo bboVar) {
        byte[] bArrArray;
        ByteBuffer byteBufferAsReadOnlyBuffer = ((uze) ((oze) iatVar.get()).b.b).a.d.asReadOnlyBuffer();
        AtomicReference atomicReference = hr3.a;
        ak3 ak3Var = (byteBufferAsReadOnlyBuffer.isReadOnly() || !byteBufferAsReadOnlyBuffer.hasArray()) ? null : new ak3(byteBufferAsReadOnlyBuffer.array(), byteBufferAsReadOnlyBuffer.arrayOffset(), byteBufferAsReadOnlyBuffer.limit());
        if (ak3Var != null && ak3Var.c == 0 && ak3Var.d == ((byte[]) ak3Var.e).length) {
            bArrArray = byteBufferAsReadOnlyBuffer.array();
        } else {
            ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr = new byte[byteBufferAsReadOnlyBuffer2.limit()];
            byteBufferAsReadOnlyBuffer2.get(bArr);
            bArrArray = bArr;
        }
        return new zc1(bArrArray);
    }

    @Override // defpackage.rwc
    public Object h(File file) {
        return ParcelFileDescriptor.open(file, 268435456);
    }

    @Override // defpackage.m3w
    public String m() {
        return "com.instagram.android";
    }

    @Override // defpackage.f910
    public void b() {
    }

    @Override // defpackage.f910
    public void e() {
    }
}
