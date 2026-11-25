package com.qazaqtour.qazaqtour.ui.map.util;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.compose.runtime.b;
import androidx.fragment.app.Fragment;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.map.MapPageContext;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.l;
import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import com.qazaqtour.qazaqtour.ui.map.util.mapcontrols.MapControlsFragment;
import com.qazaqtour.qazaqtour.ui.map.util.state.ManualCameraMode$Bounds;
import com.qazaqtour.qazaqtour.ui.map.util.state.ManualCameraMode$Location;
import com.qazaqtour.infra.ui.compose.fragment.ComposeFragment;
import com.mapbox.bindgen.Expected;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraBoundsOptions;
import com.mapbox.maps.CameraChanged;
import com.mapbox.maps.CameraChangedCallback;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.CanonicalTileID;
import com.mapbox.maps.CoordinateBounds;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.ExtensionUtils;
import com.mapbox.maps.FeatureExtensionValue;
import com.mapbox.maps.ImageHolder;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapDebugOptions;
import com.mapbox.maps.MapLoadingError;
import com.mapbox.maps.MapLoadingErrorCallback;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.QueriedFeature;
import com.mapbox.maps.QueriedRenderedFeature;
import com.mapbox.maps.QueriedSourceFeature;
import com.mapbox.maps.RenderedQueryGeometry;
import com.mapbox.maps.RenderedQueryOptions;
import com.mapbox.maps.ScreenBox;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.SourceDataLoaded;
import com.mapbox.maps.SourceQueryOptions;
import com.mapbox.maps.Style;
import com.mapbox.maps.StyleObjectInfo;
import com.mapbox.maps.plugin.LocationPuck2D;
import com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettings;
import defpackage.a0t;
import defpackage.a44;
import defpackage.a8j;
import defpackage.a930;
import defpackage.aaa;
import defpackage.aaj;
import defpackage.aij;
import defpackage.al6;
import defpackage.anc;
import defpackage.apy;
import defpackage.arj;
import defpackage.ayx;
import defpackage.b40;
import defpackage.b44;
import defpackage.b5c;
import defpackage.b9j;
import defpackage.baw;
import defpackage.bb20;
import defpackage.bdk;
import defpackage.bgg;
import defpackage.c6x;
import defpackage.ced;
import defpackage.cio;
import defpackage.cko;
import defpackage.cn1;
import defpackage.cv9;
import defpackage.cvj;
import defpackage.cwj;
import defpackage.d44;
import defpackage.d6e;
import defpackage.d8j;
import defpackage.d9d;
import defpackage.d9j;
import defpackage.d9k;
import defpackage.dfh;
import defpackage.dgc;
import defpackage.dgh;
import defpackage.dsh;
import defpackage.dvj;
import defpackage.e1s;
import defpackage.e42;
import defpackage.e44;
import defpackage.e6x;
import defpackage.e78;
import defpackage.ed1;
import defpackage.eek;
import defpackage.ehn;
import defpackage.ek3;
import defpackage.esh;
import defpackage.f44;
import defpackage.f6s;
import defpackage.fbu;
import defpackage.fio;
import defpackage.fk3;
import defpackage.fko;
import defpackage.fle;
import defpackage.ftj;
import defpackage.g1s;
import defpackage.g2k;
import defpackage.g4y;
import defpackage.g7;
import defpackage.gfj;
import defpackage.ggz;
import defpackage.gle;
import defpackage.gmf;
import defpackage.gp;
import defpackage.gsh;
import defpackage.gvj;
import defpackage.gvp;
import defpackage.gxj;
import defpackage.gzh;
import defpackage.h5n;
import defpackage.h7z;
import defpackage.h96;
import defpackage.h98;
import defpackage.hle;
import defpackage.hmf;
import defpackage.hsh;
import defpackage.hvj;
import defpackage.hvo;
import defpackage.hvw;
import defpackage.hxj;
import defpackage.hzg;
import defpackage.i1f;
import defpackage.i43;
import defpackage.iek;
import defpackage.igk;
import defpackage.ik2;
import defpackage.ik5;
import defpackage.io6;
import defpackage.isg;
import defpackage.itj;
import defpackage.ivj;
import defpackage.iz4;
import defpackage.j740;
import defpackage.j9d;
import defpackage.jhk;
import defpackage.jjn;
import defpackage.jk5;
import defpackage.jr;
import defpackage.jrj;
import defpackage.jsh;
import defpackage.jtj;
import defpackage.jvj;
import defpackage.jy9;
import defpackage.jz4;
import defpackage.k530;
import defpackage.k7i;
import defpackage.k9d;
import defpackage.k9k;
import defpackage.ka3;
import defpackage.khl;
import defpackage.kho;
import defpackage.kr1;
import defpackage.ksh;
import defpackage.ktg;
import defpackage.kvj;
import defpackage.l24;
import defpackage.l29;
import defpackage.l7l;
import defpackage.l8i;
import defpackage.l9d;
import defpackage.l9k;
import defpackage.lcw;
import defpackage.lgj;
import defpackage.lhx;
import defpackage.lki;
import defpackage.ln1;
import defpackage.lr1;
import defpackage.lsh;
import defpackage.m05;
import defpackage.m9d;
import defpackage.m9k;
import defpackage.moj;
import defpackage.mok;
import defpackage.mrj;
import defpackage.msh;
import defpackage.mvj;
import defpackage.mx8;
import defpackage.myh;
import defpackage.n0j;
import defpackage.n4k;
import defpackage.n64;
import defpackage.n9d;
import defpackage.n9j;
import defpackage.nak;
import defpackage.nhn;
import defpackage.noj;
import defpackage.nrj;
import defpackage.nuj;
import defpackage.nvj;
import defpackage.nw3;
import defpackage.o010;
import defpackage.o7l;
import defpackage.o9d;
import defpackage.oa0;
import defpackage.of8;
import defpackage.oo3;
import defpackage.osh;
import defpackage.ovj;
import defpackage.p45;
import defpackage.p9d;
import defpackage.paj;
import defpackage.phw;
import defpackage.pjf;
import defpackage.pk5;
import defpackage.plo;
import defpackage.pvj;
import defpackage.pwt;
import defpackage.py8;
import defpackage.q0o;
import defpackage.q1d;
import defpackage.q2q;
import defpackage.qbw;
import defpackage.qfj;
import defpackage.qgn;
import defpackage.qk5;
import defpackage.qlo;
import defpackage.qoi;
import defpackage.qoj;
import defpackage.r0f;
import defpackage.r6c;
import defpackage.ra0;
import defpackage.rhl;
import defpackage.rie;
import defpackage.rj3;
import defpackage.rk5;
import defpackage.rsh;
import defpackage.rt60;
import defpackage.ruj;
import defpackage.ruw;
import defpackage.s5d;
import defpackage.s5o;
import defpackage.s82;
import defpackage.sak;
import defpackage.smf;
import defpackage.soj;
import defpackage.ssh;
import defpackage.suj;
import defpackage.svj;
import defpackage.sxj;
import defpackage.tfj;
import defpackage.tos;
import defpackage.tsh;
import defpackage.tsi;
import defpackage.tth;
import defpackage.tvj;
import defpackage.tvu;
import defpackage.tzf;
import defpackage.tzj;
import defpackage.u;
import defpackage.u7k;
import defpackage.u8o;
import defpackage.uhl;
import defpackage.uiy;
import defpackage.un8;
import defpackage.unf;
import defpackage.uq50;
import defpackage.ur4;
import defpackage.ut3;
import defpackage.uuj;
import defpackage.uwf;
import defpackage.v0s;
import defpackage.v39;
import defpackage.v7k;
import defpackage.v90;
import defpackage.vbh;
import defpackage.vf3;
import defpackage.vhl;
import defpackage.vie;
import defpackage.vj2;
import defpackage.vje;
import defpackage.vlf;
import defpackage.vme;
import defpackage.vnh;
import defpackage.vo6;
import defpackage.vpj;
import defpackage.vu9;
import defpackage.vuh;
import defpackage.vuj;
import defpackage.w5x;
import defpackage.w7i;
import defpackage.w8b;
import defpackage.wak;
import defpackage.wce;
import defpackage.wtj;
import defpackage.wu9;
import defpackage.wuj;
import defpackage.wvh;
import defpackage.x34;
import defpackage.x8k;
import defpackage.x93;
import defpackage.xak;
import defpackage.xuj;
import defpackage.xvh;
import defpackage.xvj;
import defpackage.y;
import defpackage.y31;
import defpackage.y34;
import defpackage.y4c;
import defpackage.y9a;
import defpackage.ycd;
import defpackage.yg8;
import defpackage.ykg;
import defpackage.yuj;
import defpackage.yyf;
import defpackage.z;
import defpackage.z1o;
import defpackage.z34;
import defpackage.zfx;
import defpackage.zg8;
import defpackage.zuj;
import defpackage.zwe;
import io.ktor.sse.ServerSentEventKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\f\u008c\u0003\u0095\u0003\u009b\u0003\u009e\u0003¡\u0003¤\u0003\b\u0007\u0018\u0000 Æ\u00032\u00020\u00012\u00020\u00022\u00020\u00022\u00020\u00022\u00020\u0003:\u0002Ç\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u001f\u0010\u001f\u001a\u00020\u00062\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001cH\u0017¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00062\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001cH\u0016¢\u0006\u0004\b!\u0010 J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010\fJ\u0019\u0010$\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b$\u0010\fJ\u0017\u0010'\u001a\u00020\u00062\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\u0019\u0010.\u001a\u0004\u0018\u00010+2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0011H\u0016¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b2\u00103J\u0019\u00106\u001a\u00020\u00062\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b6\u00107J\u0015\u0010:\u001a\b\u0012\u0004\u0012\u00020908H\u0016¢\u0006\u0004\b:\u0010;J'\u0010?\u001a\u00020\u00062\f\u0010<\u001a\b\u0012\u0004\u0012\u000209082\b\u0010>\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\b?\u0010@J\u0013\u0010B\u001a\u00020\u0006*\u00020AH\u0003¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0006H\u0002¢\u0006\u0004\bD\u0010\u0005J\u001f\u0010E\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0006H\u0002¢\u0006\u0004\bG\u0010\u0005J\u000f\u0010H\u001a\u00020\u0006H\u0002¢\u0006\u0004\bH\u0010\u0005J\u000f\u0010I\u001a\u00020\u0006H\u0002¢\u0006\u0004\bI\u0010\u0005J\u000f\u0010J\u001a\u00020\u0006H\u0002¢\u0006\u0004\bJ\u0010\u0005J\u000f\u0010K\u001a\u00020\u0006H\u0002¢\u0006\u0004\bK\u0010\u0005J/\u0010O\u001a\u00020\u00062\u0006\u0010L\u001a\u0002042\n\b\u0002\u0010M\u001a\u0004\u0018\u0001042\n\b\u0002\u0010N\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0006H\u0002¢\u0006\u0004\bQ\u0010\u0005J\u000f\u0010R\u001a\u00020\u0006H\u0002¢\u0006\u0004\bR\u0010\u0005J\u001b\u0010W\u001a\u00020\u0006*\u00020\r2\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bU\u0010VJ\u000f\u0010X\u001a\u00020\u0006H\u0002¢\u0006\u0004\bX\u0010\u0005J\u000f\u0010Y\u001a\u00020\u0006H\u0002¢\u0006\u0004\bY\u0010\u0005J'\u0010^\u001a\u00020\u00062\u0006\u0010Z\u001a\u0002042\u0006\u0010[\u001a\u0002042\u0006\u0010]\u001a\u00020\\H\u0002¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020\u0006H\u0002¢\u0006\u0004\b`\u0010\u0005J\u000f\u0010a\u001a\u00020\u0006H\u0002¢\u0006\u0004\ba\u0010\u0005J\u001f\u0010d\u001a\u00020\u00062\u0006\u0010b\u001a\u00020\u00112\u0006\u0010c\u001a\u00020\u0011H\u0002¢\u0006\u0004\bd\u0010eJ\u0019\u0010h\u001a\u00020\u00062\b\b\u0002\u0010g\u001a\u00020fH\u0002¢\u0006\u0004\bh\u0010iJ\u0019\u0010k\u001a\u00020\u00062\b\b\u0003\u0010j\u001a\u00020fH\u0002¢\u0006\u0004\bk\u0010iJ\u000f\u0010l\u001a\u00020\u0006H\u0002¢\u0006\u0004\bl\u0010\u0005J\u0016\u0010m\u001a\b\u0012\u0004\u0012\u00020908H\u0082@¢\u0006\u0004\bm\u00103J\u000f\u0010n\u001a\u00020\u0006H\u0002¢\u0006\u0004\bn\u0010\u0005J\u0017\u0010q\u001a\u00020\u00062\u0006\u0010p\u001a\u00020oH\u0002¢\u0006\u0004\bq\u0010rJ\u0017\u0010s\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\bs\u0010\fJ\u0019\u0010t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bt\u0010\fJ\u0017\u0010v\u001a\u00020\u00062\u0006\u0010u\u001a\u00020%H\u0002¢\u0006\u0004\bv\u0010(J\u0017\u0010x\u001a\u00020\u00062\u0006\u0010w\u001a\u00020\u0011H\u0002¢\u0006\u0004\bx\u00101J#\u0010}\u001a\u00020\u00062\b\u0010z\u001a\u0004\u0018\u00010y2\b\u0010|\u001a\u0004\u0018\u00010{H\u0002¢\u0006\u0004\b}\u0010~J\u001b\u0010\u0081\u0001\u001a\u00020\u00112\u0007\u0010\u0080\u0001\u001a\u00020\u007fH\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001b\u0010\u0083\u0001\u001a\u00020\u00112\u0007\u0010\u0080\u0001\u001a\u00020\u007fH\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0082\u0001JE\u0010\u0089\u0001\u001a\u00020\u0011*\u00020o2\u0007\u0010\u0080\u0001\u001a\u00020\u007f2\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00012\u000e\u0010\u0086\u0001\u001a\t\u0012\u0005\u0012\u00030\u0084\u0001082\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001H\u0002¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0019\u0010\u008c\u0001\u001a\u00020\u0011*\u0005\u0018\u00010\u008b\u0001H\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001JP\u0010\u0091\u0001\u001a\u00020\u0006*\u00020o2\u0007\u0010\u0080\u0001\u001a\u00020\u007f2\t\b\u0002\u0010\u008e\u0001\u001a\u00020f2$\u0010\u0090\u0001\u001a\u001f\u0012\u0007\u0012\u0005\u0018\u00010\u0084\u0001\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0084\u000108\u0012\u0004\u0012\u00020\u00060\u008f\u0001H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J3\u0010\u0098\u0001\u001a\u00020\u00062\u0015\u0010\u0095\u0001\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0005\u0012\u00030\u0094\u00010\u0093\u00012\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001c\u0010\u009c\u0001\u001a\u00020\u00062\b\u0010\u009b\u0001\u001a\u00030\u009a\u0001H\u0002¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001c\u0010\u009e\u0001\u001a\u00020\u00062\b\u0010\u009b\u0001\u001a\u00030\u009a\u0001H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009d\u0001J\u001c\u0010¡\u0001\u001a\u00020\u00062\b\u0010 \u0001\u001a\u00030\u009f\u0001H\u0002¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u001c\u0010¤\u0001\u001a\u00020\u00062\t\b\u0002\u0010£\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b¤\u0001\u00101J.\u0010©\u0001\u001a\u00020\u00062\u000e\u0010¦\u0001\u001a\t\u0012\u0005\u0012\u00030¥\u0001082\n\u0010¨\u0001\u001a\u0005\u0018\u00010§\u0001H\u0002¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u001a\u0010¬\u0001\u001a\u00020\u00062\u0007\u0010«\u0001\u001a\u00020fH\u0002¢\u0006\u0005\b¬\u0001\u0010iJ\u001a\u0010\u00ad\u0001\u001a\u00020\u00062\u0007\u0010«\u0001\u001a\u00020fH\u0002¢\u0006\u0005\b\u00ad\u0001\u0010iJ\u001c\u0010²\u0001\u001a\u00030¯\u00012\u0007\u0010®\u0001\u001a\u00020fH\u0002¢\u0006\u0006\b°\u0001\u0010±\u0001J\u001c\u0010µ\u0001\u001a\u00020\u00062\b\u0010´\u0001\u001a\u00030³\u0001H\u0002¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u001a\u0010·\u0001\u001a\u00020\u00112\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u0011\u0010¹\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b¹\u0001\u0010\u0005J\u0011\u0010º\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\bº\u0001\u0010\u0005R*\u0010¼\u0001\u001a\u00030»\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R*\u0010Ã\u0001\u001a\u00030Â\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÃ\u0001\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001\"\u0006\bÇ\u0001\u0010È\u0001R*\u0010Ê\u0001\u001a\u00030É\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001\"\u0006\bÎ\u0001\u0010Ï\u0001R1\u0010Ò\u0001\u001a\n\u0012\u0005\u0012\u00030Ñ\u00010Ð\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÒ\u0001\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R!\u0010Ü\u0001\u001a\u00030Ñ\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bØ\u0001\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001R*\u0010Þ\u0001\u001a\u00030Ý\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bÞ\u0001\u0010ß\u0001\u001a\u0006\bà\u0001\u0010á\u0001\"\u0006\bâ\u0001\u0010ã\u0001R*\u0010å\u0001\u001a\u00030ä\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bå\u0001\u0010æ\u0001\u001a\u0006\bç\u0001\u0010è\u0001\"\u0006\bé\u0001\u0010ê\u0001R*\u0010ì\u0001\u001a\u00030ë\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bì\u0001\u0010í\u0001\u001a\u0006\bî\u0001\u0010ï\u0001\"\u0006\bð\u0001\u0010ñ\u0001R*\u0010ó\u0001\u001a\u00030ò\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bó\u0001\u0010ô\u0001\u001a\u0006\bõ\u0001\u0010ö\u0001\"\u0006\b÷\u0001\u0010ø\u0001R*\u0010ú\u0001\u001a\u00030ù\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bú\u0001\u0010û\u0001\u001a\u0006\bü\u0001\u0010ý\u0001\"\u0006\bþ\u0001\u0010ÿ\u0001R*\u0010\u0081\u0002\u001a\u00030\u0080\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0081\u0002\u0010\u0082\u0002\u001a\u0006\b\u0083\u0002\u0010\u0084\u0002\"\u0006\b\u0085\u0002\u0010\u0086\u0002R1\u0010\u0088\u0002\u001a\u00030\u0087\u00028\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\b\u0088\u0002\u0010\u0089\u0002\u0012\u0005\b\u008e\u0002\u0010\u0005\u001a\u0006\b\u008a\u0002\u0010\u008b\u0002\"\u0006\b\u008c\u0002\u0010\u008d\u0002R1\u0010\u008f\u0002\u001a\u00030\u0087\u00028\u0000@\u0000X\u0081.¢\u0006\u001f\n\u0006\b\u008f\u0002\u0010\u0089\u0002\u0012\u0005\b\u0092\u0002\u0010\u0005\u001a\u0006\b\u0090\u0002\u0010\u008b\u0002\"\u0006\b\u0091\u0002\u0010\u008d\u0002R,\u0010\u0094\u0002\u001a\u0005\u0018\u00010\u0093\u00028\u0000@\u0001X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0094\u0002\u0010\u0095\u0002\u001a\u0006\b\u0096\u0002\u0010\u0097\u0002\"\u0006\b\u0098\u0002\u0010\u0099\u0002R!\u0010\u009e\u0002\u001a\u00030\u009a\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009b\u0002\u0010Ù\u0001\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002R1\u0010¡\u0002\u001a\n\u0012\u0005\u0012\u00030 \u00020\u009f\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¡\u0002\u0010¢\u0002\u001a\u0006\b£\u0002\u0010¤\u0002\"\u0006\b¥\u0002\u0010¦\u0002R*\u0010¨\u0002\u001a\u00030§\u00028\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¨\u0002\u0010©\u0002\u001a\u0006\bª\u0002\u0010«\u0002\"\u0006\b¬\u0002\u0010\u00ad\u0002R*\u0010¯\u0002\u001a\u00030®\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¯\u0002\u0010°\u0002\u001a\u0006\b±\u0002\u0010²\u0002\"\u0006\b³\u0002\u0010´\u0002R*\u0010¶\u0002\u001a\u00030µ\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¶\u0002\u0010·\u0002\u001a\u0006\b¸\u0002\u0010¹\u0002\"\u0006\bº\u0002\u0010»\u0002R*\u0010½\u0002\u001a\u00030¼\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b½\u0002\u0010¾\u0002\u001a\u0006\b¿\u0002\u0010À\u0002\"\u0006\bÁ\u0002\u0010Â\u0002R*\u0010Ä\u0002\u001a\u00030Ã\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÄ\u0002\u0010Å\u0002\u001a\u0006\bÆ\u0002\u0010Ç\u0002\"\u0006\bÈ\u0002\u0010É\u0002R*\u0010Ë\u0002\u001a\u00030Ê\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bË\u0002\u0010Ì\u0002\u001a\u0006\bÍ\u0002\u0010Î\u0002\"\u0006\bÏ\u0002\u0010Ð\u0002R\u001b\u0010Ñ\u0002\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0002\u0010Ò\u0002RE\u0010Û\u0002\u001a\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010Ó\u00022\u0010\u0010Ô\u0002\u001a\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u00010Ó\u00028V@VX\u0096\u008e\u0002¢\u0006\u0018\n\u0006\bÕ\u0002\u0010Ö\u0002\u001a\u0006\b×\u0002\u0010Ø\u0002\"\u0006\bÙ\u0002\u0010Ú\u0002Rw\u0010á\u0002\u001a$\u0012\u0005\u0012\u00030Ü\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020408\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u008f\u0001¢\u0006\u0003\bÝ\u00022)\u0010Ô\u0002\u001a$\u0012\u0005\u0012\u00030Ü\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020408\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u008f\u0001¢\u0006\u0003\bÝ\u00028V@VX\u0096\u008e\u0002¢\u0006\u0018\n\u0006\bÞ\u0002\u0010Ö\u0002\u001a\u0006\bß\u0002\u0010Ø\u0002\"\u0006\bà\u0002\u0010Ú\u0002R'\u0010ä\u0002\u001a\u0012\u0012\r\u0012\u000b ã\u0002*\u0004\u0018\u00010\u00060\u00060â\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bä\u0002\u0010å\u0002R'\u0010æ\u0002\u001a\u0012\u0012\r\u0012\u000b ã\u0002*\u0004\u0018\u00010\u000f0\u000f0â\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0002\u0010å\u0002R\u001e\u0010è\u0002\u001a\t\u0012\u0004\u0012\u00020\u00110ç\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0002\u0010é\u0002R&\u0010ë\u0002\u001a\t\u0012\u0004\u0012\u00020\u00110ê\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bë\u0002\u0010ì\u0002\u001a\u0006\bë\u0002\u0010í\u0002R$\u0010î\u0002\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u000209080ç\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0002\u0010é\u0002R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u000e\u0010ï\u0002R5\u0010p\u001a\u0004\u0018\u00010o2\t\u0010Ô\u0002\u001a\u0004\u0018\u00010o8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\bð\u0002\u0010ñ\u0002\u001a\u0006\bò\u0002\u0010ó\u0002\"\u0005\bô\u0002\u0010rR5\u0010u\u001a\u0004\u0018\u00010%2\t\u0010Ô\u0002\u001a\u0004\u0018\u00010%8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\bõ\u0002\u0010ñ\u0002\u001a\u0006\bö\u0002\u0010÷\u0002\"\u0005\bø\u0002\u0010(R!\u0010ý\u0002\u001a\u00030ù\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bú\u0002\u0010Ù\u0001\u001a\u0006\bû\u0002\u0010ü\u0002R\u001c\u0010ÿ\u0002\u001a\u0005\u0018\u00010þ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0002\u0010\u0080\u0003R\u001c\u0010\u0082\u0003\u001a\u0005\u0018\u00010\u0081\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0003\u0010\u0083\u0003R\u0019\u0010\u0084\u0003\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0003\u0010\u0085\u0003R\u001b\u0010\u0086\u0003\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0003\u0010\u0087\u0003R\u001b\u0010\u0088\u0003\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0003\u0010\u0089\u0003R\u001f\u0010\u008a\u0003\u001a\b\u0012\u0004\u0012\u000209088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0003\u0010\u008b\u0003R\u0018\u0010\u008d\u0003\u001a\u00030\u008c\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0003\u0010\u008e\u0003R\u0018\u0010\u0090\u0003\u001a\u00030\u008f\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0003\u0010\u0091\u0003R\u0018\u0010\u0093\u0003\u001a\u00030\u0092\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0003\u0010\u0094\u0003R\u0018\u0010\u0096\u0003\u001a\u00030\u0095\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0003\u0010\u0097\u0003R\u0018\u0010\u0099\u0003\u001a\u00030\u0098\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0003\u0010\u009a\u0003R\u0018\u0010\u009c\u0003\u001a\u00030\u009b\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0003\u0010\u009d\u0003R\u0018\u0010\u009f\u0003\u001a\u00030\u009e\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0003\u0010 \u0003R\u0018\u0010¢\u0003\u001a\u00030¡\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0003\u0010£\u0003R\u0018\u0010¥\u0003\u001a\u00030¤\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0003\u0010¦\u0003R\u001e\u0010ª\u0003\u001a\t\u0012\u0004\u0012\u00020\u000f0§\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b¨\u0003\u0010©\u0003R\u001e\u0010\u00ad\u0003\u001a\t\u0012\u0005\u0012\u00030 \u00020\u001c8VX\u0096\u0004¢\u0006\b\u001a\u0006\b«\u0003\u0010¬\u0003R$\u0010¯\u0003\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u000209080ê\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b®\u0003\u0010í\u0002R\u001f\u0010²\u0003\u001a\n\u0012\u0005\u0012\u00030°\u00030§\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b±\u0003\u0010©\u0003R\u001f\u0010¶\u0003\u001a\n\u0012\u0005\u0012\u00030°\u00030³\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b´\u0003\u0010µ\u0003R\u0019\u0010¹\u0003\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0004¢\u0006\b\u001a\u0006\b·\u0003\u0010¸\u0003R\u001a\u0010½\u0003\u001a\u0005\u0018\u00010º\u00038BX\u0082\u0004¢\u0006\b\u001a\u0006\b»\u0003\u0010¼\u0003R\u001a\u0010Á\u0003\u001a\u0005\u0018\u00010¾\u00038BX\u0082\u0004¢\u0006\b\u001a\u0006\b¿\u0003\u0010À\u0003R\u001a\u0010Å\u0003\u001a\u0005\u0018\u00010Â\u00038BX\u0082\u0004¢\u0006\b\u001a\u0006\bÃ\u0003\u0010Ä\u0003¨\u0006Ï\u0003²\u0006\u0015\u0010Ê\u0003\u001a\n\u0012\u0005\u0012\u00030É\u00030È\u00038\nX\u008a\u0084\u0002²\u0006\u000f\u0010Ë\u0003\u001a\u0004\u0018\u0001048\nX\u008a\u0084\u0002²\u0006\r\u0010Ì\u0003\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\u000e\u0010Î\u0003\u001a\u00030Í\u00038\nX\u008a\u0084\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/util/MapDisplayFragment;", "Lcom/qazaqtour/infra/ui/compose/fragment/ComposeFragment;", "", "Lpvj;", "<init>", "()V", "", "Content", "(Lrk5;I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/mapbox/maps/MapView;", "mapView", "", "currentZoom", "", "isUpdate", "onMapReady", "(Lcom/mapbox/maps/MapView;DZ)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onStop", "onDestroyView", "Lycd;", "Llcw;", "locationSelectedFlow", "onLocationSourceReady", "(Lycd;)V", "onOverlayLocationSourceReady", "outState", "onSaveInstanceState", "onViewStateRestored", "Lcom/mapbox/maps/Style;", "style", "styleLoaded", "(Lcom/mapbox/maps/Style;)V", "Lvie;", "coordinate", "Lz1o;", "pixelForCoordinate-x-9fifI", "(Lvie;)Lz1o;", "pixelForCoordinate", "enabled", "setPanGestureEnabled", "(Z)V", "waitForMapCameraIdle", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "mapLayerUid", "tileLayerSelected", "(Ljava/lang/String;)V", "", "Lqlo;", "getOverlays", "()Ljava/util/List;", "overlayTypes", "Lcom/qazaqtour/qazaqtour/ui/map/MapPageContext;", "mapPageContext", "setOverlays", "(Ljava/util/List;Lcom/qazaqtour/qazaqtour/ui/map/MapPageContext;)V", "Lek3;", "DebugZoomLevel", "(Lek3;Lrk5;I)V", "setMapDebugging", "restoreCameraPositionFromLastState", "(DZ)V", "saveCameraPosition", "observeUiStateAndEvents", "observeOverlayTime", "observeHeatmapFilter", "orderContentLayersAboveOverlay", "layerId", "aboveLayerId", "belowLayerId", "moveLayer", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "observeViewState", "observeEvents", "Lnek;", "maxFps", "updateTargetFps-0hHLa6U", "(Lcom/mapbox/maps/MapView;I)V", "updateTargetFps", "clearTerrainOverlays", "clearConditionsAndLayerMenuSelections", "sourceId", "featureId", "Lk9d;", "source", "querySelectFeature", "(Ljava/lang/String;Ljava/lang/String;Lk9d;)V", "setMaxZoomConstraint", "addMapListeners", "isEnabled", "isMetric", "configureScaleBarPlugin", "(ZZ)V", "", "bottomSheetHeight", "configureAttributionAndLogoPlugins", "(I)V", "puck", "configureLocationComponentPlugin", "setupTrailOverlayController", "getInitialExtrasOverlayTypes", "observeCameraChanges", "Lcom/mapbox/maps/MapboxMap;", "mapboxMap", "detachMapListeners", "(Lcom/mapbox/maps/MapboxMap;)V", "saveOverlayInstanceState", "restoreSavedOverlays", "mapStyle", "handleOfflineBasePattern", "mapReady", "updateMapReady", "Lcom/mapbox/maps/CameraOptions;", "cameraOptions", "Lcom/mapbox/maps/CoordinateBounds;", "cameraBounds", "processCameraChanges", "(Lcom/mapbox/maps/CameraOptions;Lcom/mapbox/maps/CoordinateBounds;)V", "Lcom/mapbox/geojson/Point;", "point", "onMapLongClick", "(Lcom/mapbox/geojson/Point;)Z", "onMapClick", "Lcom/mapbox/maps/QueriedRenderedFeature;", "queryRenderedFeature", "queriedFeatures", "Ll9k;", "gesture", "interceptMapPress", "(Lcom/mapbox/maps/MapboxMap;Lcom/mapbox/geojson/Point;Lcom/mapbox/maps/QueriedRenderedFeature;Ljava/util/List;Ll9k;)Z", "Lcom/mapbox/geojson/Feature;", "isClusterFeature", "(Lcom/mapbox/geojson/Feature;)Z", "screenBoxClickCoordinateOffset", "Lkotlin/Function2;", "queryFeaturesResult", "queryMapFeatures", "(Lcom/mapbox/maps/MapboxMap;Lcom/mapbox/geojson/Point;ILkotlin/jvm/functions/Function2;)V", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/maps/FeatureExtensionValue;", "expected", "Lcom/mapbox/maps/QueriedFeature;", ggz.FEATURE, "onClusterClicked", "(Lcom/mapbox/bindgen/Expected;Lcom/mapbox/maps/QueriedFeature;)V", "Lcom/mapbox/maps/MapLoadingError;", "mapLoadingError", "logTileLoadError", "(Lcom/mapbox/maps/MapLoadingError;)V", "logStyleLoadError", "Leek;", "mapBoundInsets", "onCameraChangeDebounced", "(Leek;)V", "fromTouch", "clearSelections", "Lwtj;", "controllers", "Lb40;", b40.PRESENTATION_TYPE_MAP, "integrateMapControllers", "(Ljava/util/List;Lb40;)V", "height", "adjustAttributionAndLogoBottomPadding", "adjustScaleBarTopPadding", "topInsetPx", "Ld3j;", "scaleBarTopPadding-Mqa7AV8", "(I)F", "scaleBarTopPadding", "Lsxj;", "event", "showMapOptions", "(Lsxj;)V", "shouldShow3dDisclaimer", "(Lcom/qazaqtour/qazaqtour/ui/map/MapPageContext;)Z", "load3dTerrain", "unload3dTerrain", "Lkho;", "overlayFactory", "Lkho;", "getOverlayFactory$ui", "()Lkho;", "setOverlayFactory$ui", "(Lkho;)V", "Lxak;", "mapSelectionSource", "Lxak;", "getMapSelectionSource$ui", "()Lxak;", "setMapSelectionSource$ui", "(Lxak;)V", "Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/l;", "showMapOptionsBottomSheetDialog", "Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/l;", "getShowMapOptionsBottomSheetDialog$ui", "()Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/l;", "setShowMapOptionsBottomSheetDialog$ui", "(Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/l;)V", "Lwvh;", "Lbaw;", "showUpsellLazy", "Lwvh;", "getShowUpsellLazy$ui", "()Lwvh;", "setShowUpsellLazy$ui", "(Lwvh;)V", "showUpsell$delegate", "Lxvh;", "getShowUpsell", "()Lbaw;", "showUpsell", "Lkr1;", "applyMapCameraBounds", "Lkr1;", "getApplyMapCameraBounds$ui", "()Lkr1;", "setApplyMapCameraBounds$ui", "(Lkr1;)V", "Llr1;", "applyMapFlyToAnimation", "Llr1;", "getApplyMapFlyToAnimation$ui", "()Llr1;", "setApplyMapFlyToAnimation$ui", "(Llr1;)V", "Lvme;", "getClickableFeaturesUseCase", "Lvme;", "getGetClickableFeaturesUseCase$ui", "()Lvme;", "setGetClickableFeaturesUseCase$ui", "(Lvme;)V", "Lzwe;", "getTappedRouteSegmentIndexUseCase", "Lzwe;", "getGetTappedRouteSegmentIndexUseCase$ui", "()Lzwe;", "setGetTappedRouteSegmentIndexUseCase$ui", "(Lzwe;)V", "Ln64;", "cancelInFlightLongPressPanUseCase", "Ln64;", "getCancelInFlightLongPressPanUseCase$ui", "()Ln64;", "setCancelInFlightLongPressPanUseCase$ui", "(Ln64;)V", "Liek;", "mapViewBoundInsetsFlow", "Liek;", "getMapViewBoundInsetsFlow$ui", "()Liek;", "setMapViewBoundInsetsFlow$ui", "(Liek;)V", "Lio6;", "ioDispatcher", "Lio6;", "getIoDispatcher$ui", "()Lio6;", "setIoDispatcher$ui", "(Lio6;)V", "getIoDispatcher$ui$annotations", "mainDispatcher", "getMainDispatcher$ui", "setMainDispatcher$ui", "getMainDispatcher$ui$annotations", "Litj;", "mapContentProvider", "Litj;", "getMapContentProvider$ui", "()Litj;", "setMapContentProvider$ui", "(Litj;)V", "Lgxj;", "viewModel$delegate", "getViewModel", "()Lgxj;", "viewModel", "Lrhl;", "Lh5n;", "nonNorthOrientedBoundsChange", "Lrhl;", "getNonNorthOrientedBoundsChange$ui", "()Lrhl;", "setNonNorthOrientedBoundsChange$ui", "(Lrhl;)V", "Lg4y;", "systemTimeProvider", "Lg4y;", "getSystemTimeProvider$ui", "()Lg4y;", "setSystemTimeProvider$ui", "(Lg4y;)V", "Lzg8;", "debugZoomLevelEnabledFlowUseCase", "Lzg8;", "getDebugZoomLevelEnabledFlowUseCase", "()Lzg8;", "setDebugZoomLevelEnabledFlowUseCase", "(Lzg8;)V", "Lcko;", "overlaySelectedTimeProvider", "Lcko;", "getOverlaySelectedTimeProvider", "()Lcko;", "setOverlaySelectedTimeProvider", "(Lcko;)V", "Lgmf;", "heatmapFilterProvider", "Lgmf;", "getHeatmapFilterProvider", "()Lgmf;", "setHeatmapFilterProvider", "(Lgmf;)V", "Lnrj;", "mapCameraStatePreferenceDelegate", "Lnrj;", "getMapCameraStatePreferenceDelegate", "()Lnrj;", "setMapCameraStatePreferenceDelegate", "(Lnrj;)V", "Lg2k;", "mapLayerMenuExtrasRepository", "Lg2k;", "getMapLayerMenuExtrasRepository", "()Lg2k;", "setMapLayerMenuExtrasRepository", "(Lg2k;)V", MapDisplayFragment.SAVE_STATE_CAMERA_POSITION, "Lcom/mapbox/maps/CameraOptions;", "Lkotlin/Function0;", "<set-?>", "mapContent$delegate", "Luhl;", "getMapContent", "()Lkotlin/jvm/functions/Function2;", "setMapContent", "(Lkotlin/jvm/functions/Function2;)V", "mapContent", "Ltth;", "Lr5c;", "layerPositionedContent$delegate", "getLayerPositionedContent", "setLayerPositionedContent", "layerPositionedContent", "Lx93;", "kotlin.jvm.PlatformType", "cameraChangeSubject", "Lx93;", "mapZoomSubject", "Lvhl;", "_isFlyingTo", "Lvhl;", "Lc6x;", "isFlyingToFlow", "Lc6x;", "()Lc6x;", "_appliedOverlayFlow", "Lcom/mapbox/maps/MapView;", "mapboxMap$delegate", "Lv0s;", "getMapboxMap", "()Lcom/mapbox/maps/MapboxMap;", "setMapboxMap", "mapStyle$delegate", "getMapStyle", "()Lcom/mapbox/maps/Style;", "setMapStyle", "Lq0o;", "offlineBasePatternFactory$delegate", "getOfflineBasePatternFactory", "()Lq0o;", "offlineBasePatternFactory", "Lfio;", "overlayMapController", "Lfio;", "Lqoj;", "mapTerrainController", "Lqoj;", "isBoundsChangeUserInitiated", "Z", "lastAppliedPuckDrawable", "Ljava/lang/Integer;", "overlayTraceMapPageContext", "Lcom/qazaqtour/qazaqtour/ui/map/MapPageContext;", "overlayTypesToRestore", "Ljava/util/List;", "gvj", "onMapClickListener", "Lgvj;", "Ls5o;", "onMapLongClickListener", "Ls5o;", "Lcom/mapbox/maps/CameraChangedCallback;", "onCameraChangeCallback", "Lcom/mapbox/maps/CameraChangedCallback;", "xuj", "flyToAnimatorListener", "Lxuj;", "Lcom/mapbox/maps/MapLoadingErrorCallback;", "onMapLoadedErrorCallback", "Lcom/mapbox/maps/MapLoadingErrorCallback;", "hvj", "onMoveListener", "Lhvj;", "ivj", "onRotateListener", "Livj;", "jvj", "onScaleListener", "Ljvj;", "kvj", "onShoveListener", "Lkvj;", "Lqgn;", "getMapZoomObservable", "()Lqgn;", "mapZoomObservable", "getMapBoundsChangeFlow", "()Lycd;", "mapBoundsChangeFlow", "getAppliedOverlayFlow", "appliedOverlayFlow", "Lwak;", "getMapSelectionObservable", "mapSelectionObservable", "Llhx;", "getMapSelectionRequest", "()Llhx;", "mapSelectionRequest", "getCurrentMapZoom", "()Ljava/lang/Double;", "currentMapZoom", "Ln9d;", "getScaleBarPlugin", "()Ln9d;", "scaleBarPlugin", "Ll9d;", "getAttributionPlugin", "()Ll9d;", "attributionPlugin", "Lm9d;", "getLogoPlugin", "()Lm9d;", "logoPlugin", "Companion", "uuj", "Lbgg;", "Lo9d;", "plugins", "styleJson", "shouldShow", "Lhxj;", "viewState", "ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MapDisplayFragment extends ComposeFragment implements pvj {
    private static final long CAMERA_CHANGE_DEBOUNCE_MILLIS = 100;
    private static final int COLOR_STRING_MASK = 16777215;
    public static final double DEFAULT_USER_ZOOM_LEVEL = 11.0d;
    private static final long DURATION_ANIMATION_ZOOM_IN = 1200;
    private static final double MAX_ZOOM_LEVEL = 18.0d;
    private static final String SAVE_APPLIED_OVERLAYS = "savedAppliedOverlays";
    public static final String SAVE_CAMERA_STATE_POSITION_TAG = "saveCameraStatePositionTag";
    public static final String SAVE_RESTORE_CAMERA_STATE_POSITION = "saveCameraStatePosition";
    private static final String SAVE_STATE_CAMERA_POSITION = "savedCameraPosition";
    public static final String TAG = "MapDisplayFragment";
    private static final int TAP_TARGET_SCREEN_BOX_SIZE_HALF = 50;
    private final vhl _appliedOverlayFlow;
    private final vhl _isFlyingTo;
    public kr1 applyMapCameraBounds;
    public lr1 applyMapFlyToAnimation;
    private final x93 cameraChangeSubject;
    public n64 cancelInFlightLongPressPanUseCase;
    public zg8 debugZoomLevelEnabledFlowUseCase;
    private final xuj flyToAnimatorListener;
    public vme getClickableFeaturesUseCase;
    public zwe getTappedRouteSegmentIndexUseCase;
    public gmf heatmapFilterProvider;
    public io6 ioDispatcher;
    private boolean isBoundsChangeUserInitiated;
    private final c6x isFlyingToFlow;
    private Integer lastAppliedPuckDrawable;

    /* JADX INFO: renamed from: layerPositionedContent$delegate, reason: from kotlin metadata */
    private final uhl layerPositionedContent;
    public io6 mainDispatcher;
    public nrj mapCameraStatePreferenceDelegate;

    /* JADX INFO: renamed from: mapContent$delegate, reason: from kotlin metadata */
    private final uhl mapContent;
    private itj mapContentProvider;
    public g2k mapLayerMenuExtrasRepository;
    public xak mapSelectionSource;

    /* JADX INFO: renamed from: mapStyle$delegate, reason: from kotlin metadata */
    private final v0s mapStyle;
    private qoj mapTerrainController;
    private MapView mapView;
    public iek mapViewBoundInsetsFlow;
    private final x93 mapZoomSubject;

    /* JADX INFO: renamed from: mapboxMap$delegate, reason: from kotlin metadata */
    private final v0s mapboxMap;
    public rhl nonNorthOrientedBoundsChange;

    /* JADX INFO: renamed from: offlineBasePatternFactory$delegate, reason: from kotlin metadata */
    private final xvh offlineBasePatternFactory;
    private final CameraChangedCallback onCameraChangeCallback;
    private final gvj onMapClickListener;
    private final MapLoadingErrorCallback onMapLoadedErrorCallback;
    private final s5o onMapLongClickListener;
    private final hvj onMoveListener;
    private final ivj onRotateListener;
    private final jvj onScaleListener;
    private final kvj onShoveListener;
    public kho overlayFactory;
    private fio overlayMapController;
    public cko overlaySelectedTimeProvider;
    private MapPageContext overlayTraceMapPageContext;
    private List<? extends qlo> overlayTypesToRestore;
    private CameraOptions savedCameraPosition;
    public l showMapOptionsBottomSheetDialog;

    /* JADX INFO: renamed from: showUpsell$delegate, reason: from kotlin metadata */
    private final xvh showUpsell;
    public wvh showUpsellLazy;
    public g4y systemTimeProvider;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final xvh viewModel;
    static final /* synthetic */ dgh[] $$delegatedProperties = {new khl(MapDisplayFragment.class, "mapboxMap", "getMapboxMap()Lcom/mapbox/maps/MapboxMap;", 0), new khl(MapDisplayFragment.class, "mapStyle", "getMapStyle()Lcom/mapbox/maps/Style;", 0)};
    public static final uuj Companion = new uuj();
    public static final int $stable = 8;
    private static final List<String> DefaultLayerOrder = iz4.j(tsh.Selected.getId(), ssh.Selected.getId(), msh.Selected.getId(), lsh.National.getId(), lsh.Other.getId(), msh.OffTrail.getId(), hsh.Selected.getId(), hsh.Default.getId(), esh.GroundReports.getId(), esh.Trails.getId(), tsh.Default.getId(), ssh.Default.getId(), hsh.Collapsed.getId(), lsh.NonInteractive.getId());

    public MapDisplayFragment() {
        final byte b = 0;
        this.showUpsell = myh.b(new Function0(this) { // from class: tuj
            public final /* synthetic */ MapDisplayFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                MapDisplayFragment mapDisplayFragment = this.c;
                switch (b2) {
                    case 0:
                        return MapDisplayFragment.showUpsell_delegate$lambda$0(mapDisplayFragment);
                    default:
                        return mapDisplayFragment.getViewModelFactory();
                }
            }
        });
        final byte b2 = 1;
        this.viewModel = new g7(tos.a.b(gxj.class), new nvj(this, b), new Function0(this) { // from class: tuj
            public final /* synthetic */ MapDisplayFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                MapDisplayFragment mapDisplayFragment = this.c;
                switch (b3) {
                    case 0:
                        return MapDisplayFragment.showUpsell_delegate$lambda$0(mapDisplayFragment);
                    default:
                        return mapDisplayFragment.getViewModelFactory();
                }
            }
        }, new nvj(this, b2));
        vlf vlfVar = vlf.t;
        this.mapContent = b.d(null, vlfVar);
        this.layerPositionedContent = b.d(null, vlfVar);
        this.cameraChangeSubject = new x93();
        this.mapZoomSubject = new x93();
        e6x e6xVarO = al6.O(Boolean.FALSE);
        this._isFlyingTo = e6xVarO;
        this.isFlyingToFlow = oo3.s(e6xVarO);
        y9a y9aVar = y9a.b;
        this._appliedOverlayFlow = al6.O(y9aVar);
        suj sujVar = new suj(this, b2);
        dgh[] dghVarArr = $$delegatedProperties;
        dghVarArr[0].getClass();
        this.mapboxMap = new rt60(this, sujVar);
        this.mapStyle = e78.i(this).a(this, dghVarArr[1]);
        this.offlineBasePatternFactory = myh.b(new a8j(b2));
        this.overlayTypesToRestore = y9aVar;
        this.onMapClickListener = new gvj(this);
        this.onMapLongClickListener = new s5o() { // from class: puj
            @Override // defpackage.s5o
            public final boolean a(Point point) {
                return MapDisplayFragment.onMapLongClickListener$lambda$0(this.a, point);
            }
        };
        this.onCameraChangeCallback = new e42(this, (byte) 16);
        this.flyToAnimatorListener = new xuj(this);
        this.onMapLoadedErrorCallback = new MapLoadingErrorCallback() { // from class: quj
            @Override // com.mapbox.maps.MapLoadingErrorCallback
            public final void run(MapLoadingError mapLoadingError) {
                MapDisplayFragment.onMapLoadedErrorCallback$lambda$0(this.b, mapLoadingError);
            }
        };
        this.onMoveListener = new hvj(this);
        this.onRotateListener = new ivj(this);
        this.onScaleListener = new jvj(this);
        this.onShoveListener = new kvj(this);
    }

    private static final bgg Content$lambda$0(w5x w5xVar) {
        return (bgg) w5xVar.getValue();
    }

    private static final String Content$lambda$1(w5x w5xVar) {
        return (String) w5xVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$2$0$0(MapDisplayFragment mapDisplayFragment, MapView mapView) {
        mapView.getClass();
        Double currentMapZoom = mapDisplayFragment.getCurrentMapZoom();
        mapDisplayFragment.onMapReady(mapView, currentMapZoom != null ? currentMapZoom.doubleValue() : 11.0d, false);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$4(MapDisplayFragment mapDisplayFragment, int i, rk5 rk5Var, int i2) {
        mapDisplayFragment.Content(rk5Var, p45.i0(i | 1));
        return Unit.a;
    }

    private final void DebugZoomLevel(ek3 ek3Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1985459954);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(ek3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(this) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            boolean zH = wceVar.h(getDebugZoomLevelEnabledFlowUseCase());
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = ((of8) getDebugZoomLevelEnabledFlowUseCase()).a();
                wceVar.R0(objO0);
            }
            if (DebugZoomLevel$lambda$1(hvo.t((ycd) objO0, Boolean.FALSE, null, null, null, wceVar, 48, 14))) {
                wceVar.F0(1452358094);
                CameraOptions cameraOptions = DebugZoomLevel$lambda$2(hvo.u(getViewModel().J, wceVar, 0)).d;
                Double zoom = cameraOptions != null ? cameraOptions.getZoom() : null;
                if (zoom == null) {
                    wceVar.F0(1452476947);
                    wceVar.C();
                } else {
                    wceVar.F0(1452476948);
                    double dDoubleValue = zoom.doubleValue();
                    ka3 ka3Var = jy9.c;
                    o7l o7lVarG0 = ut3.G0(ek3Var.a(l7l.b, ka3Var), 64.0f, 32.0f);
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarG1 = ut3.G0(yg8.n(o7lVarG0, py8.d.d(wceVar), pwt.b(12.0f)), 8.0f, 4.0f);
                    mok mokVarC = rj3.c(ka3Var, false);
                    int iHashCode = Long.hashCode(wceVar.N());
                    q2q q2qVarP = wceVar.P();
                    o7l o7lVarF = e78.F(wceVar, o7lVarG1);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.U()) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    vlf.u.I(new apy(fbu.f((int) dDoubleValue, "Zoom Level: ")), null, null, l29.d, uiy.Size50, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                    wceVar.z();
                    wceVar.C();
                }
                wceVar.C();
            } else {
                wceVar.F0(1453286420);
                wceVar.C();
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(this, ek3Var, i, (byte) 11);
        }
    }

    private static final boolean DebugZoomLevel$lambda$1(w5x w5xVar) {
        return ((Boolean) w5xVar.getValue()).booleanValue();
    }

    private static final hxj DebugZoomLevel$lambda$2(w5x w5xVar) {
        return (hxj) w5xVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DebugZoomLevel$lambda$4(MapDisplayFragment mapDisplayFragment, ek3 ek3Var, int i, rk5 rk5Var, int i2) {
        mapDisplayFragment.DebugZoomLevel(ek3Var, rk5Var, p45.i0(i | 1));
        return Unit.a;
    }

    private final void addMapListeners() {
        MapboxMap mapboxMap = getMapboxMap();
        if (mapboxMap != null) {
            gvj gvjVar = this.onMapClickListener;
            gvjVar.getClass();
            mapboxMap.gesturesPlugin(new y31(gvjVar, (byte) 8));
            s5o s5oVar = this.onMapLongClickListener;
            s5oVar.getClass();
            mapboxMap.gesturesPlugin(new hle(s5oVar, (byte) 0));
            hvj hvjVar = this.onMoveListener;
            hvjVar.getClass();
            mapboxMap.gesturesPlugin(new y31(hvjVar, (byte) 9));
            ivj ivjVar = this.onRotateListener;
            ivjVar.getClass();
            mapboxMap.gesturesPlugin(new y31(ivjVar, (byte) 10));
            jvj jvjVar = this.onScaleListener;
            jvjVar.getClass();
            mapboxMap.gesturesPlugin(new y31(jvjVar, (byte) 11));
            kvj kvjVar = this.onShoveListener;
            kvjVar.getClass();
            mapboxMap.gesturesPlugin(new y31(kvjVar, (byte) 12));
            mapboxMap.subscribeCameraChanged(this.onCameraChangeCallback);
            mapboxMap.subscribeMapLoadingError(this.onMapLoadedErrorCallback);
            mapboxMap.subscribeSourceDataLoaded(getViewModel().P);
            mapboxMap.subscribeMapLoaded(getViewModel().Q);
            mapboxMap.subscribeStyleLoaded(getViewModel().R);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void adjustAttributionAndLogoBottomPadding(int height) {
        l9d attributionPlugin = getAttributionPlugin();
        if (attributionPlugin != null) {
            attributionPlugin.a().invoke(d9d.a(attributionPlugin.b(), 0.0f, u8o.C(height), 7));
        }
        m9d logoPlugin = getLogoPlugin();
        if (logoPlugin != null) {
            logoPlugin.a().invoke(d9d.a(logoPlugin.b(), 0.0f, u8o.C(height), 7));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void adjustScaleBarTopPadding(int height) {
        n9d scaleBarPlugin = getScaleBarPlugin();
        if (scaleBarPlugin != null) {
            scaleBarPlugin.a().invoke(d9d.a(scaleBarPlugin.b(), m54scaleBarTopPaddingMqa7AV8(height), 0.0f, 13));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearConditionsAndLayerMenuSelections() {
        e6x e6xVar;
        Object value;
        ArrayList arrayList;
        vhl vhlVar = this._appliedOverlayFlow;
        do {
            e6xVar = (e6x) vhlVar;
            value = e6xVar.getValue();
            arrayList = new ArrayList();
            for (Object obj : (List) value) {
                qlo.Companion.getClass();
                if (!plo.b().contains((qlo) obj)) {
                    arrayList.add(obj);
                }
            }
            fio fioVar = this.overlayMapController;
            if (fioVar != null) {
                fioVar.f(arrayList);
            }
            getViewModel().O6(arrayList);
        } while (!e6xVar.k(value, arrayList));
    }

    private final void clearSelections(boolean fromTouch) {
        y.a(TAG, "clearSelections: fromTouch " + fromTouch);
        getMapSelectionSource$ui().a.g(new nak(fromTouch));
    }

    public static /* synthetic */ void clearSelections$default(MapDisplayFragment mapDisplayFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        mapDisplayFragment.clearSelections(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearTerrainOverlays() {
        fio fioVar = this.overlayMapController;
        if (fioVar != null) {
            List listR3 = fioVar.R3();
            qlo.Companion.getClass();
            List<? extends qlo> listP0 = CollectionsKt.p0(listR3, plo.c());
            if (listP0 != null) {
                setOverlays(listP0, null);
            }
        }
    }

    private final void configureAttributionAndLogoPlugins(int bottomSheetHeight) {
        float fC = u8o.C(0);
        g7 g7Var = getViewModel().i;
        u7k u7kVarE0 = isg.e0(((l24) g7Var.b).b, (Resources) g7Var.c);
        int i = u7kVarE0.a;
        g7 g7Var2 = getViewModel().i;
        l24 l24Var = (l24) g7Var2.b;
        v7k v7kVar = l24Var.c;
        if (v7kVar == null) {
            v7kVar = l24Var.b;
        }
        u7k u7kVarE1 = isg.e0(v7kVar, (Resources) g7Var2.c);
        y.e(TAG, "configureAttributionAndLogoPlugins: padding " + u7kVarE0);
        m05 m05Var = new m05(R.attr.denaliColorNeutralBlack);
        float fC2 = u8o.C(u7kVarE1.b);
        float fC3 = u8o.C(bottomSheetHeight);
        getViewModel().C6(new l9d(new d9d(u8o.C(u7kVarE1.c + i), fC2, fC, fC3 < 0.0f ? 0.0f : fC3, 0), m05Var));
        float fC4 = u8o.C(u7kVarE0.b);
        float fC5 = u8o.C(bottomSheetHeight);
        getViewModel().C6(new m9d(new d9d(u8o.C(i), fC4, fC, fC5 < 0.0f ? 0.0f : fC5, 0)));
    }

    public static void configureAttributionAndLogoPlugins$default(MapDisplayFragment mapDisplayFragment, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = ((Number) mapDisplayFragment.getViewModel().X.b.getValue()).intValue();
        }
        mapDisplayFragment.configureAttributionAndLogoPlugins(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void configureLocationComponentPlugin(int puck) {
        y.a(TAG, "configureLocationComponentPlugin: setting location provider");
        MapView mapView = this.mapView;
        if (mapView != null) {
            d9k plugin = mapView.getPlugin("MAPBOX_LOCATION_COMPONENT_PLUGIN_ID");
            plugin.getClass();
            b9j b9jVar = (b9j) plugin;
            jhk jhkVar = getViewModel().j;
            if (jhkVar == null) {
                jhkVar = null;
            }
            if (jhkVar != null) {
                paj pajVar = b9jVar.e;
                if (pajVar != null) {
                    pajVar.a(b9jVar);
                }
                b9jVar.e = jhkVar;
                if (b9jVar.f) {
                    jhkVar.b(b9jVar);
                }
                Unit unit = Unit.a;
                tfj.i(getTelemetry().a(), TAG, "Set location provider: " + jhkVar, null, 12);
            }
            d9j d9jVarA = b9jVar.j().a();
            configureLocationComponentPlugin$lambda$0$1(puck, this, d9jVarA);
            LocationComponentSettings locationComponentSettingsA = d9jVarA.a();
            b9jVar.l(locationComponentSettingsA.b);
            b9jVar.m = locationComponentSettingsA;
            b9jVar.h();
        }
    }

    public static /* synthetic */ void configureLocationComponentPlugin$default(MapDisplayFragment mapDisplayFragment, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = R.drawable.ic_puck_and_cone;
        }
        mapDisplayFragment.configureLocationComponentPlugin(i);
    }

    private static final Unit configureLocationComponentPlugin$lambda$0$1(int i, MapDisplayFragment mapDisplayFragment, d9j d9jVar) {
        d9jVar.getClass();
        d9jVar.b = true;
        d9jVar.k = true;
        ImageHolder imageHolder = null;
        d9jVar.a = new LocationPuck2D(imageHolder, ImageHolder.INSTANCE.from(i), imageHolder, 29);
        tfj.i(mapDisplayFragment.getTelemetry().a(), TAG, "configureLocationComponentPlugin: location component enabled", null, 12);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void configureScaleBarPlugin(boolean isEnabled, boolean isMetric) {
        y.e(TAG, "configureScaleBarPlugin");
        if (isEnabled) {
            float fM54scaleBarTopPaddingMqa7AV8 = m54scaleBarTopPaddingMqa7AV8(((Number) getViewModel().Z.b.getValue()).intValue());
            g7 g7Var = getViewModel().i;
            float fC = u8o.C(isg.e0(((l24) g7Var.b).b, (Resources) g7Var.c).c);
            float fC2 = u8o.C(0);
            g7 g7Var2 = getViewModel().i;
            getViewModel().C6(new n9d(new d9d(u8o.C(isg.e0(((l24) g7Var2.b).b, (Resources) g7Var2.c).a), fM54scaleBarTopPaddingMqa7AV8, fC, fC2, 0), isMetric));
        }
    }

    private final void detachMapListeners(MapboxMap mapboxMap) {
        gvj gvjVar = this.onMapClickListener;
        mapboxMap.getClass();
        gvjVar.getClass();
        mapboxMap.gesturesPlugin(new gp(gvjVar, (byte) 22));
        s5o s5oVar = this.onMapLongClickListener;
        s5oVar.getClass();
        mapboxMap.gesturesPlugin(new hle(s5oVar, (byte) 1));
        hvj hvjVar = this.onMoveListener;
        hvjVar.getClass();
        mapboxMap.gesturesPlugin(new gp(hvjVar, (byte) 23));
        ivj ivjVar = this.onRotateListener;
        ivjVar.getClass();
        mapboxMap.gesturesPlugin(new gp(ivjVar, (byte) 24));
        jvj jvjVar = this.onScaleListener;
        jvjVar.getClass();
        mapboxMap.gesturesPlugin(new gp(jvjVar, (byte) 25));
        kvj kvjVar = this.onShoveListener;
        kvjVar.getClass();
        mapboxMap.gesturesPlugin(new gp(kvjVar, (byte) 26));
        vhl vhlVar = this._isFlyingTo;
        Boolean bool = Boolean.FALSE;
        e6x e6xVar = (e6x) vhlVar;
        e6xVar.getClass();
        e6xVar.m(null, bool);
    }

    private final l9d getAttributionPlugin() {
        Object next;
        Iterator it = ((Iterable) getViewModel().T.b.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((o9d) next) instanceof l9d));
        if (next instanceof l9d) {
            return (l9d) next;
        }
        return null;
    }

    private final Double getCurrentMapZoom() {
        CameraState cameraState;
        MapboxMap mapboxMap = getMapboxMap();
        if (mapboxMap == null || (cameraState = mapboxMap.getCameraState()) == null) {
            return null;
        }
        return Double.valueOf(cameraState.getZoom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x00b1 A[PHI: r2 r3 r6
  0x00b1: PHI (r2v5 qlo) = (r2v3 qlo), (r2v7 qlo) binds: [B:22:0x00ad, B:16:0x0054] A[DONT_GENERATE, DONT_INLINE]
  0x00b1: PHI (r3v5 java.util.List) = (r3v2 java.util.List), (r3v8 java.util.List) binds: [B:22:0x00ad, B:16:0x0054] A[DONT_GENERATE, DONT_INLINE]
  0x00b1: PHI (r6v12 java.lang.Object) = (r6v11 java.lang.Object), (r6v1 java.lang.Object) binds: [B:22:0x00ad, B:16:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x00d2 A[PHI: r2 r3 r6
  0x00d2: PHI (r2v8 qlo) = (r2v6 qlo), (r2v10 qlo) binds: [B:25:0x00cf, B:15:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x00d2: PHI (r3v9 java.util.List) = (r3v6 java.util.List), (r3v12 java.util.List) binds: [B:25:0x00cf, B:15:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x00d2: PHI (r6v17 java.lang.Object) = (r6v16 java.lang.Object), (r6v1 java.lang.Object) binds: [B:25:0x00cf, B:15:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x00f3 A[PHI: r2 r3 r6
  0x00f3: PHI (r2v11 qlo) = (r2v9 qlo), (r2v13 qlo) binds: [B:28:0x00f0, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x00f3: PHI (r3v13 java.util.List) = (r3v10 java.util.List), (r3v16 java.util.List) binds: [B:28:0x00f0, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x00f3: PHI (r6v22 java.lang.Object) = (r6v21 java.lang.Object), (r6v1 java.lang.Object) binds: [B:28:0x00f0, B:14:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x0114 A[PHI: r2 r3 r6
  0x0114: PHI (r2v14 qlo) = (r2v12 qlo), (r2v16 qlo) binds: [B:31:0x0111, B:13:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x0114: PHI (r3v17 java.util.List) = (r3v14 java.util.List), (r3v22 java.util.List) binds: [B:31:0x0111, B:13:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x0114: PHI (r6v27 java.lang.Object) = (r6v26 java.lang.Object), (r6v1 java.lang.Object) binds: [B:31:0x0111, B:13:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x0135  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getInitialExtrasOverlayTypes(Continuation<? super List<? extends qlo>> continuation) {
        yuj yujVar;
        List listM0;
        qlo qloVar;
        List listL0;
        qlo qloVar2;
        List listL1;
        qlo qloVar3;
        List listL2;
        qlo qloVar4;
        List listL3;
        qlo qloVar5;
        List listL4;
        qlo qloVar6;
        Object objC;
        List list;
        qlo qloVar7;
        if (continuation instanceof yuj) {
            yujVar = (yuj) continuation;
            int i = yujVar.l;
            if ((i & Level.ALL_INT) != 0) {
                yujVar.l = i - Level.ALL_INT;
            } else {
                yujVar = new yuj(this, continuation);
            }
        } else {
            yujVar = new yuj(this, continuation);
        }
        Object objC2 = yujVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        switch (yujVar.l) {
            case 0:
                hzg.W(objC2);
                Set set = g2k.c;
                listM0 = CollectionsKt.M0(d8j.J());
                qloVar = qlo.YourWaypointsOverlay;
                g2k mapLayerMenuExtrasRepository = getMapLayerMenuExtrasRepository();
                yujVar.h = listM0;
                yujVar.i = qloVar;
                yujVar.l = 1;
                objC2 = mapLayerMenuExtrasRepository.c(qloVar, yujVar);
                if (objC2 != vo6Var) {
                    listL0 = gfj.l0(listM0, qloVar, ((Boolean) objC2).booleanValue());
                    qloVar2 = qlo.CommunityWaypointsOverlay;
                    g2k mapLayerMenuExtrasRepository2 = getMapLayerMenuExtrasRepository();
                    yujVar.h = listL0;
                    yujVar.i = qloVar2;
                    yujVar.l = 2;
                    objC2 = mapLayerMenuExtrasRepository2.c(qloVar2, yujVar);
                    if (objC2 != vo6Var) {
                        listL1 = gfj.l0(listL0, qloVar2, ((Boolean) objC2).booleanValue());
                        qloVar3 = qlo.CommunityWaypointsOvernightSpotsOverlay;
                        g2k mapLayerMenuExtrasRepository3 = getMapLayerMenuExtrasRepository();
                        yujVar.h = listL1;
                        yujVar.i = qloVar3;
                        yujVar.l = 3;
                        objC2 = mapLayerMenuExtrasRepository3.c(qloVar3, yujVar);
                        if (objC2 != vo6Var) {
                            listL2 = gfj.l0(listL1, qloVar3, ((Boolean) objC2).booleanValue());
                            qloVar4 = qlo.CommunityWaypointsWaterSourcesOverlay;
                            g2k mapLayerMenuExtrasRepository4 = getMapLayerMenuExtrasRepository();
                            yujVar.h = listL2;
                            yujVar.i = qloVar4;
                            yujVar.l = 4;
                            objC2 = mapLayerMenuExtrasRepository4.c(qloVar4, yujVar);
                            if (objC2 != vo6Var) {
                                listL3 = gfj.l0(listL2, qloVar4, ((Boolean) objC2).booleanValue());
                                qloVar5 = qlo.CommunityWaypointsLandmarksOverlay;
                                g2k mapLayerMenuExtrasRepository5 = getMapLayerMenuExtrasRepository();
                                yujVar.h = listL3;
                                yujVar.i = qloVar5;
                                yujVar.l = 5;
                                objC2 = mapLayerMenuExtrasRepository5.c(qloVar5, yujVar);
                                if (objC2 != vo6Var) {
                                    listL4 = gfj.l0(listL3, qloVar5, ((Boolean) objC2).booleanValue());
                                    qloVar6 = qlo.NearbyTrailsOverlay;
                                    g2k mapLayerMenuExtrasRepository6 = getMapLayerMenuExtrasRepository();
                                    yujVar.h = listL4;
                                    yujVar.i = qloVar6;
                                    yujVar.l = 6;
                                    objC = mapLayerMenuExtrasRepository6.c(qloVar6, yujVar);
                                    if (objC != vo6Var) {
                                        list = listL4;
                                        objC2 = objC;
                                        qloVar7 = qloVar6;
                                        return gfj.l0(list, qloVar7, ((Boolean) objC2).booleanValue());
                                    }
                                }
                            }
                        }
                    }
                }
                return vo6Var;
            case 1:
                qloVar = yujVar.i;
                listM0 = yujVar.h;
                hzg.W(objC2);
                listL0 = gfj.l0(listM0, qloVar, ((Boolean) objC2).booleanValue());
                qloVar2 = qlo.CommunityWaypointsOverlay;
                g2k mapLayerMenuExtrasRepository7 = getMapLayerMenuExtrasRepository();
                yujVar.h = listL0;
                yujVar.i = qloVar2;
                yujVar.l = 2;
                objC2 = mapLayerMenuExtrasRepository7.c(qloVar2, yujVar);
                if (objC2 != vo6Var) {
                    listL1 = gfj.l0(listL0, qloVar2, ((Boolean) objC2).booleanValue());
                    qloVar3 = qlo.CommunityWaypointsOvernightSpotsOverlay;
                    g2k mapLayerMenuExtrasRepository8 = getMapLayerMenuExtrasRepository();
                    yujVar.h = listL1;
                    yujVar.i = qloVar3;
                    yujVar.l = 3;
                    objC2 = mapLayerMenuExtrasRepository8.c(qloVar3, yujVar);
                    if (objC2 != vo6Var) {
                        listL2 = gfj.l0(listL1, qloVar3, ((Boolean) objC2).booleanValue());
                        qloVar4 = qlo.CommunityWaypointsWaterSourcesOverlay;
                        g2k mapLayerMenuExtrasRepository9 = getMapLayerMenuExtrasRepository();
                        yujVar.h = listL2;
                        yujVar.i = qloVar4;
                        yujVar.l = 4;
                        objC2 = mapLayerMenuExtrasRepository9.c(qloVar4, yujVar);
                        if (objC2 != vo6Var) {
                            listL3 = gfj.l0(listL2, qloVar4, ((Boolean) objC2).booleanValue());
                            qloVar5 = qlo.CommunityWaypointsLandmarksOverlay;
                            g2k mapLayerMenuExtrasRepository10 = getMapLayerMenuExtrasRepository();
                            yujVar.h = listL3;
                            yujVar.i = qloVar5;
                            yujVar.l = 5;
                            objC2 = mapLayerMenuExtrasRepository10.c(qloVar5, yujVar);
                            if (objC2 != vo6Var) {
                                listL4 = gfj.l0(listL3, qloVar5, ((Boolean) objC2).booleanValue());
                                qloVar6 = qlo.NearbyTrailsOverlay;
                                g2k mapLayerMenuExtrasRepository11 = getMapLayerMenuExtrasRepository();
                                yujVar.h = listL4;
                                yujVar.i = qloVar6;
                                yujVar.l = 6;
                                objC = mapLayerMenuExtrasRepository11.c(qloVar6, yujVar);
                                if (objC != vo6Var) {
                                    list = listL4;
                                    objC2 = objC;
                                    qloVar7 = qloVar6;
                                    return gfj.l0(list, qloVar7, ((Boolean) objC2).booleanValue());
                                }
                            }
                        }
                    }
                }
                return vo6Var;
            case 2:
                qloVar2 = yujVar.i;
                listL0 = yujVar.h;
                hzg.W(objC2);
                listL1 = gfj.l0(listL0, qloVar2, ((Boolean) objC2).booleanValue());
                qloVar3 = qlo.CommunityWaypointsOvernightSpotsOverlay;
                g2k mapLayerMenuExtrasRepository12 = getMapLayerMenuExtrasRepository();
                yujVar.h = listL1;
                yujVar.i = qloVar3;
                yujVar.l = 3;
                objC2 = mapLayerMenuExtrasRepository12.c(qloVar3, yujVar);
                if (objC2 != vo6Var) {
                    listL2 = gfj.l0(listL1, qloVar3, ((Boolean) objC2).booleanValue());
                    qloVar4 = qlo.CommunityWaypointsWaterSourcesOverlay;
                    g2k mapLayerMenuExtrasRepository13 = getMapLayerMenuExtrasRepository();
                    yujVar.h = listL2;
                    yujVar.i = qloVar4;
                    yujVar.l = 4;
                    objC2 = mapLayerMenuExtrasRepository13.c(qloVar4, yujVar);
                    if (objC2 != vo6Var) {
                        listL3 = gfj.l0(listL2, qloVar4, ((Boolean) objC2).booleanValue());
                        qloVar5 = qlo.CommunityWaypointsLandmarksOverlay;
                        g2k mapLayerMenuExtrasRepository14 = getMapLayerMenuExtrasRepository();
                        yujVar.h = listL3;
                        yujVar.i = qloVar5;
                        yujVar.l = 5;
                        objC2 = mapLayerMenuExtrasRepository14.c(qloVar5, yujVar);
                        if (objC2 != vo6Var) {
                            listL4 = gfj.l0(listL3, qloVar5, ((Boolean) objC2).booleanValue());
                            qloVar6 = qlo.NearbyTrailsOverlay;
                            g2k mapLayerMenuExtrasRepository15 = getMapLayerMenuExtrasRepository();
                            yujVar.h = listL4;
                            yujVar.i = qloVar6;
                            yujVar.l = 6;
                            objC = mapLayerMenuExtrasRepository15.c(qloVar6, yujVar);
                            if (objC != vo6Var) {
                                list = listL4;
                                objC2 = objC;
                                qloVar7 = qloVar6;
                                return gfj.l0(list, qloVar7, ((Boolean) objC2).booleanValue());
                            }
                        }
                    }
                }
                return vo6Var;
            case 3:
                qloVar3 = yujVar.i;
                listL1 = yujVar.h;
                hzg.W(objC2);
                listL2 = gfj.l0(listL1, qloVar3, ((Boolean) objC2).booleanValue());
                qloVar4 = qlo.CommunityWaypointsWaterSourcesOverlay;
                g2k mapLayerMenuExtrasRepository16 = getMapLayerMenuExtrasRepository();
                yujVar.h = listL2;
                yujVar.i = qloVar4;
                yujVar.l = 4;
                objC2 = mapLayerMenuExtrasRepository16.c(qloVar4, yujVar);
                if (objC2 != vo6Var) {
                    listL3 = gfj.l0(listL2, qloVar4, ((Boolean) objC2).booleanValue());
                    qloVar5 = qlo.CommunityWaypointsLandmarksOverlay;
                    g2k mapLayerMenuExtrasRepository17 = getMapLayerMenuExtrasRepository();
                    yujVar.h = listL3;
                    yujVar.i = qloVar5;
                    yujVar.l = 5;
                    objC2 = mapLayerMenuExtrasRepository17.c(qloVar5, yujVar);
                    if (objC2 != vo6Var) {
                        listL4 = gfj.l0(listL3, qloVar5, ((Boolean) objC2).booleanValue());
                        qloVar6 = qlo.NearbyTrailsOverlay;
                        g2k mapLayerMenuExtrasRepository18 = getMapLayerMenuExtrasRepository();
                        yujVar.h = listL4;
                        yujVar.i = qloVar6;
                        yujVar.l = 6;
                        objC = mapLayerMenuExtrasRepository18.c(qloVar6, yujVar);
                        if (objC != vo6Var) {
                            list = listL4;
                            objC2 = objC;
                            qloVar7 = qloVar6;
                            return gfj.l0(list, qloVar7, ((Boolean) objC2).booleanValue());
                        }
                    }
                }
                return vo6Var;
            case 4:
                qloVar4 = yujVar.i;
                listL2 = yujVar.h;
                hzg.W(objC2);
                listL3 = gfj.l0(listL2, qloVar4, ((Boolean) objC2).booleanValue());
                qloVar5 = qlo.CommunityWaypointsLandmarksOverlay;
                g2k mapLayerMenuExtrasRepository19 = getMapLayerMenuExtrasRepository();
                yujVar.h = listL3;
                yujVar.i = qloVar5;
                yujVar.l = 5;
                objC2 = mapLayerMenuExtrasRepository19.c(qloVar5, yujVar);
                if (objC2 != vo6Var) {
                    listL4 = gfj.l0(listL3, qloVar5, ((Boolean) objC2).booleanValue());
                    qloVar6 = qlo.NearbyTrailsOverlay;
                    g2k mapLayerMenuExtrasRepository110 = getMapLayerMenuExtrasRepository();
                    yujVar.h = listL4;
                    yujVar.i = qloVar6;
                    yujVar.l = 6;
                    objC = mapLayerMenuExtrasRepository110.c(qloVar6, yujVar);
                    if (objC != vo6Var) {
                        list = listL4;
                        objC2 = objC;
                        qloVar7 = qloVar6;
                        return gfj.l0(list, qloVar7, ((Boolean) objC2).booleanValue());
                    }
                }
                return vo6Var;
            case 5:
                qloVar5 = yujVar.i;
                listL3 = yujVar.h;
                hzg.W(objC2);
                listL4 = gfj.l0(listL3, qloVar5, ((Boolean) objC2).booleanValue());
                qloVar6 = qlo.NearbyTrailsOverlay;
                g2k mapLayerMenuExtrasRepository111 = getMapLayerMenuExtrasRepository();
                yujVar.h = listL4;
                yujVar.i = qloVar6;
                yujVar.l = 6;
                objC = mapLayerMenuExtrasRepository111.c(qloVar6, yujVar);
                if (objC != vo6Var) {
                    list = listL4;
                    objC2 = objC;
                    qloVar7 = qloVar6;
                    return gfj.l0(list, qloVar7, ((Boolean) objC2).booleanValue());
                }
                return vo6Var;
            case 6:
                qloVar7 = yujVar.i;
                list = yujVar.h;
                hzg.W(objC2);
                return gfj.l0(list, qloVar7, ((Boolean) objC2).booleanValue());
            default:
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    private final m9d getLogoPlugin() {
        Object next;
        Iterator it = ((Iterable) getViewModel().T.b.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((o9d) next) instanceof m9d));
        if (next instanceof m9d) {
            return (m9d) next;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Style getMapStyle() {
        return (Style) this.mapStyle.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MapboxMap getMapboxMap() {
        return (MapboxMap) this.mapboxMap.getValue(this, $$delegatedProperties[0]);
    }

    private final q0o getOfflineBasePatternFactory() {
        return (q0o) this.offlineBasePatternFactory.getValue();
    }

    private final n9d getScaleBarPlugin() {
        Object next;
        Iterator it = ((Iterable) getViewModel().T.b.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((o9d) next) instanceof n9d));
        if (next instanceof n9d) {
            return (n9d) next;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final baw getShowUpsell() {
        Object value = this.showUpsell.getValue();
        value.getClass();
        return (baw) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final gxj getViewModel() {
        return (gxj) this.viewModel.getValue();
    }

    private final void handleOfflineBasePattern(Style mapStyle) {
        if (mapStyle.styleLayerExists("offline-base-grid")) {
            q0o offlineBasePatternFactory = getOfflineBasePatternFactory();
            Context contextRequireContext = requireContext();
            contextRequireContext.getClass();
            offlineBasePatternFactory.getClass();
            mapStyle.addImage("offline_base_pattern", q0o.a(contextRequireContext));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void integrateMapControllers(List<? extends wtj> controllers, b40 map) {
        Object[] objArr;
        try {
            Style mapStyle = getMapStyle();
            if (mapStyle != null) {
                try {
                    Iterator<T> it = controllers.iterator();
                    while (true) {
                        objArr = 0;
                        if (!it.hasNext()) {
                            break;
                        }
                        wtj wtjVar = (wtj) it.next();
                        wtjVar.b(mapStyle);
                        y.a(TAG, "integrating: " + wtjVar);
                        if (map != null) {
                            vpj vpjVar = wtjVar instanceof vpj ? (vpj) wtjVar : null;
                            if (vpjVar != null) {
                                vpjVar.f(map);
                            }
                            nuj nujVar = wtjVar instanceof nuj ? (nuj) wtjVar : null;
                            if (nujVar != null) {
                                nujVar.c(map, dgc.Undefined);
                            }
                        }
                    }
                    gxj viewModel = getViewModel();
                    viewModel.getClass();
                    ln1.f0(a930.G(viewModel), null, null, new ra0((Object) viewModel, (Continuation) (objArr == true ? 1 : 0), (byte) 8), 3);
                } catch (MapboxStyleException e) {
                    y.h(TAG, "integrateMapControllers: style invalidated, awaiting reload: " + e.getMessage());
                    Unit unit = Unit.a;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final boolean interceptMapPress(MapboxMap mapboxMap, Point point, QueriedRenderedFeature queriedRenderedFeature, List<QueriedRenderedFeature> list, l9k l9kVar) {
        QueriedFeature queriedFeature;
        m9k m9kVar = getViewModel().A;
        if (m9kVar == null) {
            return false;
        }
        Feature feature = (queriedRenderedFeature == null || (queriedFeature = queriedRenderedFeature.getQueriedFeature()) == null) ? null : queriedFeature.getFeature();
        ScreenCoordinate screenCoordinatePixelForCoordinate = mapboxMap.pixelForCoordinate(point);
        zwe getTappedRouteSegmentIndexUseCase$ui = getGetTappedRouteSegmentIndexUseCase$ui();
        List<QueriedRenderedFeature> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((QueriedRenderedFeature) it.next()).getQueriedFeature().getFeature());
        }
        getTappedRouteSegmentIndexUseCase$ui.getClass();
        return m9kVar.F(new k9k(tsi.Q(point), (((long) Float.floatToRawIntBits((float) screenCoordinatePixelForCoordinate.getX())) << 32) | (((long) Float.floatToRawIntBits((float) screenCoordinatePixelForCoordinate.getY())) & 4294967295L), l9kVar, feature != null ? r6c.h(feature) : null, isClusterFeature(feature), feature != null && feature.hasProperty("path"), zwe.a(arrayList)));
    }

    private final boolean isClusterFeature(Feature feature) {
        return feature != null && feature.hasProperty("point_count") && feature.getNumberProperty("point_count").intValue() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void load3dTerrain() {
        if (((jrj) ((g1s) getViewModel().i.f).b.getValue()).p && this.mapTerrainController == null) {
            xak mapSelectionSource$ui = getMapSelectionSource$ui();
            l8i viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            qoj qojVar = new qoj(mapSelectionSource$ui, vbh.B(viewLifecycleOwner.getLifecycle()));
            this.mapTerrainController = qojVar;
            getViewModel().B6(a.c(qojVar), null);
        }
    }

    private final void logStyleLoadError(MapLoadingError mapLoadingError) {
        y.e(TAG, "Map style load error: " + mapLoadingError);
    }

    private final void logTileLoadError(MapLoadingError mapLoadingError) {
        qbw qbwVar;
        y.h(TAG, "Map tile load error: " + mapLoadingError.getTileId());
        CanonicalTileID tileId = mapLoadingError.getTileId();
        Continuation continuation = null;
        if (tileId != null) {
            gxj viewModel = getViewModel();
            long x = tileId.getX();
            long y = tileId.getY();
            long z = tileId.getZ();
            viewModel.getClass();
            qbwVar = new qbw(gxj.Q6(x + 1, y + 1, z), gxj.Q6(x, y, z));
        } else {
            qbwVar = null;
        }
        if (qbwVar != null) {
            gxj viewModel2 = getViewModel();
            bdk bdkVar = new bdk(qbwVar);
            viewModel2.getClass();
            e6x e6xVar = viewModel2.L1;
            e6xVar.getClass();
            e6xVar.m(null, bdkVar);
            if (((Boolean) viewModel2.H1.getValue()).booleanValue() && viewModel2.u.isConnected()) {
                ln1.f0(a930.G(viewModel2), null, null, new xvj(viewModel2, continuation, (byte) 3), 3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mapboxMap_delegate$lambda$0(MapDisplayFragment mapDisplayFragment, MapboxMap mapboxMap) {
        if (mapboxMap != null) {
            y.e(TAG, "Cleaning up mapbox map");
            mapDisplayFragment.savedCameraPosition = ExtensionUtils.toCameraOptions$default(mapboxMap.getCameraState(), null, 1, null);
            mapDisplayFragment.detachMapListeners(mapboxMap);
        }
        return Unit.a;
    }

    private final void moveLayer(String layerId, String aboveLayerId, String belowLayerId) {
        MapboxMap mapboxMap = getMapboxMap();
        if (mapboxMap != null) {
            mapboxMap.moveStyleLayer(layerId, new LayerPosition(aboveLayerId, belowLayerId, null));
        }
    }

    public static /* synthetic */ void moveLayer$default(MapDisplayFragment mapDisplayFragment, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        mapDisplayFragment.moveLayer(str, str2, str3);
    }

    private final void observeCameraChanges() {
        ehn ehnVarW = this.cameraChangeSubject.m(CAMERA_CHANGE_DEBOUNCE_MILLIS).w(tvu.e);
        vf3 vf3VarJ = cn1.j(new h96(getMapViewBoundInsetsFlow$ui().a, (byte) 2), h.b);
        zuj zujVar = zuj.b;
        vnh vnhVarD0 = ln1.D0(new jjn(new i1f((byte) 21), ehnVarW, vf3VarJ), TAG, "Error updating camera state", null, new suj(this, (byte) 0), 4);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ut3.l0(vnhVarD0, viewLifecycleOwner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair observeCameraChanges$lambda$0(Function2 function2, Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        return (Pair) function2.invoke(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeCameraChanges$lambda$1(MapDisplayFragment mapDisplayFragment, Pair pair) {
        mapDisplayFragment.onCameraChangeDebounced((eek) pair.c);
        return Unit.a;
    }

    private final void observeEvents() {
        y.a(TAG, "EVENT_FLOW start collection");
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        un8 un8Var = new un8(viewLifecycleOwner);
        e1s e1sVar = getViewModel().M;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new cvj(un8Var, k7i.STARTED, e1sVar, null, this, (byte) 0), 3);
    }

    private final void observeHeatmapFilter() {
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        g1s g1sVarA = ((hmf) getHeatmapFilterProvider()).a();
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new cvj(un8VarC, k7i.STARTED, g1sVarA, null, this, (byte) 1), 3);
    }

    private final void observeOverlayTime() {
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        w8b w8bVar = new w8b(((fko) getOverlaySelectedTimeProvider()).a(), (byte) 3);
        k7i k7iVar = k7i.STARTED;
        Continuation continuation = null;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new unf(un8VarC, k7iVar, (ycd) w8bVar, continuation, (Object) this, (byte) 8), 3);
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new cvj(un8VarC, k7iVar, ((fko) getOverlaySelectedTimeProvider()).b(), continuation, this, (byte) 2), 3);
    }

    private final void observeUiStateAndEvents() {
        byte b = 0;
        y.a(TAG, "observeUiStateAndEvents: mapStyle: " + (getMapStyle() != null) + ", mapboxMap: " + (getMapboxMap() != null));
        observeViewState();
        observeEvents();
        observeOverlayTime();
        observeHeatmapFilter();
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        Continuation continuation = null;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new dvj(this, continuation, b), 3);
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new dvj(this, continuation, (byte) 3), 3);
    }

    private final void observeViewState() {
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        g1s g1sVar = getViewModel().J;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new cvj(un8VarC, k7i.STARTED, g1sVar, null, this, (byte) 3), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q0o offlineBasePatternFactory_delegate$lambda$0() {
        return new q0o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCameraChangeCallback$lambda$0(MapDisplayFragment mapDisplayFragment, CameraChanged cameraChanged) {
        cameraChanged.getClass();
        mapDisplayFragment.cameraChangeSubject.g(Unit.a);
    }

    private final void onCameraChangeDebounced(eek mapBoundInsets) {
        MapboxMap mapboxMap = getMapboxMap();
        if (mapboxMap == null) {
            return;
        }
        hxj hxjVar = (hxj) getViewModel().J.b.getValue();
        hxjVar.getClass();
        boolean z = hxjVar.c.compareTo(n4k.STARTED) >= 0 ? this.isBoundsChangeUserInitiated : false;
        rie rieVarK = vbh.k(mapboxMap, mapBoundInsets);
        y.e(TAG, "Camera change debounced, byUser: " + z + ", bounds: " + rieVarK + ", insets: " + mapBoundInsets);
        ln1.f0(vbh.B(getViewLifecycleOwner().getLifecycle()), null, null, new oa0((Object) this, (Object) new h5n(rieVarK, mapboxMap.getCameraState().getBearing(), z, false, mapboxMap.getCameraState().getZoom()), (Continuation) null, (byte) 21), 3);
        this.mapZoomSubject.g(Double.valueOf(mapboxMap.getCameraState().getZoom()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [y9a] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.ArrayList] */
    private final void onClusterClicked(Expected<String, FeatureExtensionValue> expected, QueriedFeature feature) {
        ?? arrayList;
        Feature feature2;
        FeatureExtensionValue value = expected.getValue();
        if (value != null) {
            List<Feature> featureCollection = value.getFeatureCollection();
            if (((featureCollection == null || (feature2 = (Feature) CollectionsKt.firstOrNull(featureCollection)) == null) ? null : r6c.h(feature2)) != null) {
                if (featureCollection != null) {
                    arrayList = new ArrayList();
                    Iterator it = featureCollection.iterator();
                    while (it.hasNext()) {
                        Geometry geometry = ((Feature) it.next()).geometry();
                        Point point = geometry instanceof Point ? (Point) geometry : null;
                        lcw lcwVarC0 = point != null ? j740.c0(point) : null;
                        if (lcwVarC0 != null) {
                            arrayList.add(lcwVarC0);
                        }
                    }
                } else {
                    arrayList = y9a.b;
                }
                qbw qbwVarJ0 = bb20.J0(arrayList);
                if (qbwVarJ0 != null) {
                    getMapSelectionSource$ui().a.g(new sak(h98.TrailMarkers.getDatasourceSuffix(), bb20.H(qbwVarJ0)));
                    return;
                }
                return;
            }
            gxj viewModel = getViewModel();
            viewModel.getClass();
            feature.getClass();
            FeatureExtensionValue value2 = expected.getValue();
            if (value2 != null) {
                CopyOnWriteArrayList copyOnWriteArrayList = viewModel.C;
                ArrayList<ur4> arrayList2 = new ArrayList();
                for (Object obj : copyOnWriteArrayList) {
                    if (obj instanceof ur4) {
                        arrayList2.add(obj);
                    }
                }
                for (ur4 ur4Var : arrayList2) {
                    Feature feature3 = feature.getFeature();
                    feature3.getClass();
                    ur4Var.c(feature3, value2.getFeatureCollection());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean onMapClick(Point point) {
        MapboxMap mapboxMap = getMapboxMap();
        byte b = 0;
        if (mapboxMap == null || !getViewModel().z) {
            return false;
        }
        queryMapFeatures(mapboxMap, point, 50, new ruj(this, mapboxMap, point, b));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext, yo6] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final Unit onMapClick$lambda$0(MapDisplayFragment mapDisplayFragment, MapboxMap mapboxMap, Point point, QueriedRenderedFeature queriedRenderedFeature, List list) {
        ?? r5;
        Object obj;
        Continuation continuation;
        Object geoJsonClusterLeaves$default;
        list.getClass();
        if (!mapDisplayFragment.interceptMapPress(mapboxMap, point, queriedRenderedFeature, list, l9k.Tap)) {
            Continuation continuation2 = null;
            if (queriedRenderedFeature != null) {
                Feature feature = queriedRenderedFeature.getQueriedFeature().getFeature();
                feature.getClass();
                if (mapDisplayFragment.isClusterFeature(feature)) {
                    String source = queriedRenderedFeature.getQueriedFeature().getSource();
                    source.getClass();
                    geoJsonClusterLeaves$default = MapboxMap.getGeoJsonClusterLeaves$default(mapboxMap, source, feature, feature.getNumberProperty("point_count").longValue(), 0L, new qoi(mapDisplayFragment, queriedRenderedFeature, (byte) 2), 8, null);
                    r5 = 0;
                } else {
                    gxj viewModel = mapDisplayFragment.getViewModel();
                    QueriedFeature queriedFeature = queriedRenderedFeature.getQueriedFeature();
                    queriedFeature.getClass();
                    viewModel.getClass();
                    y.a("MapDisplayFragmentViewModel", "onMapFeatureClicked: " + queriedFeature + ServerSentEventKt.SPACE);
                    Feature feature2 = queriedFeature.getFeature();
                    feature2.getClass();
                    x8k x8kVarH = r6c.h(feature2);
                    if (x8kVarH == null) {
                        Continuation continuation3 = null;
                        CopyOnWriteArrayList copyOnWriteArrayList = viewModel.C;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : copyOnWriteArrayList) {
                            if (obj2 instanceof tzj) {
                                arrayList.add(obj2);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj = null;
                                break;
                            }
                            Object next = it.next();
                            if (((tzj) next).d(feature2)) {
                                obj = next;
                                break;
                            }
                        }
                        tzj tzjVar = (tzj) obj;
                        if (tzjVar != null) {
                            d6e.C("onMapFeatureClicked handled by ", tos.a.b(tzjVar.getClass()).A(), "MapDisplayFragmentViewModel");
                            continuation = continuation3;
                        } else {
                            ln1.f0(a930.G(viewModel), null, null, new xvj(viewModel, continuation3, (byte) 6), 3);
                            continuation = continuation3;
                        }
                    } else if (x8kVarH.e()) {
                        ln1.f0(a930.G(viewModel), null, null, new lki((Object) viewModel, (Object) x8kVarH, continuation2, (byte) 24), 3);
                        continuation = null;
                    } else {
                        Continuation continuation4 = null;
                        ln1.f0(a930.G(viewModel), null, null, new n0j(viewModel, x8kVarH, j9d.b, continuation4, (byte) 7), 3);
                        continuation = continuation4;
                    }
                    geoJsonClusterLeaves$default = Unit.a;
                    r5 = continuation;
                }
                if (geoJsonClusterLeaves$default == null) {
                }
            } else {
                r5 = 0;
            }
            gxj viewModel2 = mapDisplayFragment.getViewModel();
            viewModel2.getClass();
            ln1.f0(a930.G(viewModel2), r5, r5, new cwj(viewModel2, r5, (byte) 0), 3);
            Unit unit = Unit.a;
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMapClick$lambda$0$0$0(MapDisplayFragment mapDisplayFragment, QueriedRenderedFeature queriedRenderedFeature, Expected expected) {
        expected.getClass();
        QueriedFeature queriedFeature = queriedRenderedFeature.getQueriedFeature();
        queriedFeature.getClass();
        mapDisplayFragment.onClusterClicked(expected, queriedFeature);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMapLoadedErrorCallback$lambda$0(MapDisplayFragment mapDisplayFragment, MapLoadingError mapLoadingError) {
        mapLoadingError.getClass();
        int i = wuj.a[mapLoadingError.getType().ordinal()];
        if (i == 1) {
            mapDisplayFragment.logTileLoadError(mapLoadingError);
        } else {
            if (i != 2) {
                return;
            }
            mapDisplayFragment.logStyleLoadError(mapLoadingError);
        }
    }

    private final boolean onMapLongClick(Point point) {
        MapboxMap mapboxMap;
        if (!getViewModel().z || (mapboxMap = getMapboxMap()) == null) {
            return false;
        }
        n64 cancelInFlightLongPressPanUseCase$ui = getCancelInFlightLongPressPanUseCase$ui();
        aaj aajVar = new aaj(this, (byte) 7);
        cancelInFlightLongPressPanUseCase$ui.getClass();
        n64.b(aajVar);
        queryMapFeatures$default(this, mapboxMap, point, 0, new ruj(this, mapboxMap, point, (byte) 1), 2, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onMapLongClick$lambda$0$0(MapDisplayFragment mapDisplayFragment, MapboxMap mapboxMap, Point point, QueriedRenderedFeature queriedRenderedFeature, List list) {
        list.getClass();
        boolean zInterceptMapPress = mapDisplayFragment.interceptMapPress(mapboxMap, point, queriedRenderedFeature, list, l9k.LongPress);
        mapDisplayFragment.getCancelInFlightLongPressPanUseCase$ui().a(zInterceptMapPress, mapDisplayFragment.mapView, new aaj(mapDisplayFragment, (byte) 8));
        if (!zInterceptMapPress) {
            byte b = 25;
            Continuation continuation = null;
            if (queriedRenderedFeature != null) {
                Feature feature = queriedRenderedFeature.getQueriedFeature().getFeature();
                feature.getClass();
                if (!r6c.d(feature) && !r6c.e(feature)) {
                    gxj viewModel = mapDisplayFragment.getViewModel();
                    vie vieVarQ = tsi.Q(point);
                    viewModel.getClass();
                    ln1.f0(a930.G(viewModel), null, null, new lki(viewModel, vieVarQ, continuation, b), 3);
                }
            } else {
                gxj viewModel2 = mapDisplayFragment.getViewModel();
                vie vieVarQ2 = tsi.Q(point);
                viewModel2.getClass();
                ln1.f0(a930.G(viewModel2), null, null, new lki(viewModel2, vieVarQ2, continuation, b), 3);
            }
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onMapLongClickListener$lambda$0(MapDisplayFragment mapDisplayFragment, Point point) {
        point.getClass();
        return mapDisplayFragment.onMapLongClick(point);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void orderContentLayersAboveOverlay() {
        String strF;
        ArrayList arrayListS0 = CollectionsKt.s0(DefaultLayerOrder, iz4.j(jsh.Location.getId(), ksh.Location.getId(), gsh.Default.getId(), osh.Selected.getId(), osh.Default.getId(), dsh.Fill.getId(), dsh.Line.getId()));
        int i = 0;
        for (Object obj : arrayListS0) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            moveLayer((String) obj, "overlay_map_divider", (String) CollectionsKt.W(i - 1, arrayListS0));
            i = i2;
        }
        Style mapStyle = getMapStyle();
        if (mapStyle == null || (strF = pjf.F(mapStyle)) == null) {
            return;
        }
        rsh rshVar = rsh.Segments;
        moveLayer$default(this, rshVar.getId(), null, strF, 2, null);
        moveLayer$default(this, rsh.Base.getId(), null, rshVar.getId(), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processCameraChanges(final CameraOptions cameraOptions, final CoordinateBounds cameraBounds) {
        EdgeInsets padding;
        final MapboxMap mapboxMap = getMapboxMap();
        if (mapboxMap == null) {
            y.e(TAG, "Unable to process camera changes, map not ready");
            return;
        }
        if (cameraBounds == null) {
            if (cameraOptions != null) {
                getApplyMapFlyToAnimation$ui().a(mapboxMap, cameraOptions, lr1.b);
                return;
            } else {
                y.e(TAG, "Unable to apply update: CameraOptions could not be calculated");
                return;
            }
        }
        final kr1 applyMapCameraBounds$ui = getApplyMapCameraBounds$ui();
        applyMapCameraBounds$ui.getClass();
        final EdgeInsets edgeInsets = (cameraOptions == null || (padding = cameraOptions.getPadding()) == null) ? new EdgeInsets(0.0d, 0.0d, 0.0d, 0.0d) : padding;
        List<Point> listJ = iz4.j(cameraBounds.getNortheast(), cameraBounds.getSouthwest());
        CameraOptions cameraOptionsBuild = new CameraOptions.Builder().pitch(cameraOptions != null ? cameraOptions.getPitch() : null).build();
        cameraOptionsBuild.getClass();
        mapboxMap.cameraForCoordinates(listJ, cameraOptionsBuild, edgeInsets, null, null, new Function1() { // from class: jr1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CameraOptions cameraOptions2 = (CameraOptions) obj;
                cameraOptions2.getClass();
                kr1 kr1Var = applyMapCameraBounds$ui;
                tfj tfjVarA = kr1Var.a.a();
                StringBuilder sb = new StringBuilder("Calculated ");
                sb.append(cameraOptions2);
                sb.append(" from bounds ");
                CoordinateBounds coordinateBounds = cameraBounds;
                sb.append(coordinateBounds);
                sb.append(", padding: ");
                sb.append(edgeInsets);
                sb.append(", camera options: ");
                sb.append(cameraOptions);
                tfj.i(tfjVarA, "ApplyMapCameraBoundsUseCase", sb.toString(), null, 12);
                Point pointCenter = coordinateBounds.center();
                pointCenter.getClass();
                vie vieVarQ = tsi.Q(pointCenter);
                ov3 ov3Var = kr1Var.b;
                MapboxMap mapboxMap2 = mapboxMap;
                kr1Var.c.a(mapboxMap2, cameraOptions2, r6c.a(mapboxMap2, vieVarQ, ov3Var));
                return Unit.a;
            }
        });
    }

    private final void queryMapFeatures(MapboxMap mapboxMap, Point point, int i, Function2<? super QueriedRenderedFeature, ? super List<QueriedRenderedFeature>, Unit> function2) {
        ScreenCoordinate screenCoordinatePixelForCoordinate = mapboxMap.pixelForCoordinate(point);
        double d = i;
        mapboxMap.queryRenderedFeatures(new RenderedQueryGeometry(new ScreenBox(new ScreenCoordinate(screenCoordinatePixelForCoordinate.getX() - d, screenCoordinatePixelForCoordinate.getY() - d), new ScreenCoordinate(screenCoordinatePixelForCoordinate.getX() + d, screenCoordinatePixelForCoordinate.getY() + d))), new RenderedQueryOptions(null, null), new v90(this, point, function2, (byte) 14));
    }

    public static /* synthetic */ void queryMapFeatures$default(MapDisplayFragment mapDisplayFragment, MapboxMap mapboxMap, Point point, int i, Function2 function2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        mapDisplayFragment.queryMapFeatures(mapboxMap, point, i, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void queryMapFeatures$lambda$0(MapDisplayFragment mapDisplayFragment, Point point, Function2 function2, Expected expected) {
        ArrayList arrayList;
        Pair pair;
        Object next;
        expected.getClass();
        mapDisplayFragment.getGetClickableFeaturesUseCase$ui().getClass();
        point.getClass();
        List<QueriedRenderedFeature> list = (List) expected.getValue();
        if (list != null) {
            arrayList = new ArrayList();
            for (QueriedRenderedFeature queriedRenderedFeature : list) {
                Geometry geometry = queriedRenderedFeature.getQueriedFeature().getFeature().geometry();
                Point point2 = geometry instanceof Point ? (Point) geometry : null;
                Pair pair2 = point2 != null ? new Pair(queriedRenderedFeature, point2) : null;
                if (pair2 != null) {
                    arrayList.add(pair2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                Feature feature = ((QueriedRenderedFeature) ((Pair) obj).b).getQueriedFeature().getFeature();
                feature.getClass();
                if (feature.hasProperty("path") || feature.hasProperty("point_count") || feature.hasProperty(p9d.MapPinType.getKey())) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    double dA = a0t.c0(point).a(a0t.c0((Point) ((Pair) next).c), o010.METERS);
                    do {
                        Object next2 = it.next();
                        double dA2 = a0t.c0(point).a(a0t.c0((Point) ((Pair) next2).c), o010.METERS);
                        if (Double.compare(dA, dA2) > 0) {
                            next = next2;
                            dA = dA2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            pair = (Pair) next;
        } else {
            pair = null;
        }
        QueriedRenderedFeature queriedRenderedFeature2 = pair != null ? (QueriedRenderedFeature) pair.b : null;
        Object obj2 = (List) expected.getValue();
        if (obj2 == null) {
            obj2 = y9a.b;
        }
        function2.invoke(queriedRenderedFeature2, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void querySelectFeature(String sourceId, String featureId, k9d source) {
        MapboxMap mapboxMap = getMapboxMap();
        if (mapboxMap != null) {
            String key = p9d.Id.getKey();
            key.getClass();
            b5c[] b5cVarArr = {new b5c(key)};
            y4c y4cVar = new y4c("get");
            y4cVar.a(b5cVarArr[0]);
            b5c b5cVarC = y4cVar.c();
            featureId.getClass();
            b5c[] b5cVarArr2 = {b5cVarC, new b5c(featureId)};
            y4c y4cVar2 = new y4c("==");
            for (int i = 0; i < 2; i++) {
                y4cVar2.a(b5cVarArr2[i]);
            }
            mapboxMap.querySourceFeatures(sourceId, new SourceQueryOptions(null, y4cVar2.c()), new s82(sourceId, (Object) featureId, (Object) this, (Object) source, (byte) 3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void querySelectFeature$lambda$0$0(String str, String str2, MapDisplayFragment mapDisplayFragment, k9d k9dVar, Expected expected) {
        expected.getClass();
        if (!expected.isValue()) {
            y.h(TAG, "Mapbox query failure: " + expected.getError());
            return;
        }
        List list = (List) expected.getValue();
        Continuation continuation = null;
        QueriedSourceFeature queriedSourceFeature = list != null ? (QueriedSourceFeature) CollectionsKt.firstOrNull(list) : null;
        if (queriedSourceFeature == null) {
            y.h(TAG, "No mapbox query matches: " + str + ServerSentEventKt.SPACE + str2);
            return;
        }
        Feature feature = queriedSourceFeature.getQueriedFeature().getFeature();
        feature.getClass();
        x8k x8kVarH = r6c.h(feature);
        if (x8kVarH == null) {
            y.h(TAG, "Failed to convert feature to pin: " + feature);
        } else {
            gxj viewModel = mapDisplayFragment.getViewModel();
            viewModel.getClass();
            k9dVar.getClass();
            ln1.f0(a930.G(viewModel), null, null, new n0j(viewModel, x8kVarH, k9dVar, continuation, (byte) 7), 3);
        }
    }

    private final void restoreCameraPositionFromLastState(double currentZoom, boolean isUpdate) {
        String string;
        MapboxMap mapboxMap;
        CameraState cameraState;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(SAVE_CAMERA_STATE_POSITION_TAG)) == null) {
            string = "";
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && arguments2.getBoolean(SAVE_RESTORE_CAMERA_STATE_POSITION, false) && string.length() > 0) {
            mrj mrjVarA = getMapCameraStatePreferenceDelegate().a(string);
            if (mrjVarA != null) {
                CameraOptions cameraOptionsBuild = new CameraOptions.Builder().center(Point.fromLngLat(mrjVarA.c(), mrjVarA.b())).zoom(Double.valueOf(mrjVarA.e())).bearing(Double.valueOf(mrjVarA.a())).pitch(Double.valueOf(mrjVarA.d())).build();
                y.e(TAG, "Restoring camera position from preferences with tag '" + string + "': " + mrjVarA);
                MapboxMap mapboxMap2 = getMapboxMap();
                if (mapboxMap2 != null) {
                    cameraOptionsBuild.getClass();
                    mapboxMap2.setCamera(cameraOptionsBuild);
                    return;
                }
                return;
            }
            return;
        }
        CameraOptions cameraOptions = this.savedCameraPosition;
        if (cameraOptions != null) {
            y.e(TAG, "Restoring saved camera position from saved state");
            MapboxMap mapboxMap3 = getMapboxMap();
            if (mapboxMap3 != null) {
                mapboxMap3.setCamera(cameraOptions);
            }
            this.savedCameraPosition = null;
            return;
        }
        y.e(TAG, "Restoring camera position to last known location");
        CameraOptions.Builder builder = new CameraOptions.Builder();
        vie vieVarU = getViewModel().f.u();
        CameraOptions cameraOptionsBuild2 = builder.center(vieVarU != null ? tsi.R(vieVarU) : null).zoom(Double.valueOf(currentZoom)).build();
        MapboxMap mapboxMap4 = getMapboxMap();
        if (mapboxMap4 != null) {
            cameraOptionsBuild2.getClass();
            Long lValueOf = Long.valueOf(DURATION_ANIMATION_ZOOM_IN);
            Unit unit = Unit.a;
            isg.B(mapboxMap4, cameraOptionsBuild2, new soj(null, lValueOf, null, null), this.flyToAnimatorListener);
        }
        if (!isUpdate || (mapboxMap = getMapboxMap()) == null || (cameraState = mapboxMap.getCameraState()) == null) {
            return;
        }
        getViewModel().K6(new arj(hzg.c0(cameraState)));
    }

    private final void restoreSavedOverlays(Bundle savedInstanceState) {
        String[] stringArray;
        if (savedInstanceState == null || (stringArray = savedInstanceState.getStringArray(SAVE_APPLIED_OVERLAYS)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            plo ploVar = qlo.Companion;
            str.getClass();
            ploVar.getClass();
            qlo qloVarA = plo.a(str);
            if (qloVarA != null) {
                arrayList.add(qloVarA);
            }
        }
        y.a(TAG, "restoreOverlayInstanceState: " + arrayList);
        this.overlayTypesToRestore = arrayList;
    }

    private final void saveCameraPosition() {
        CameraState cameraState;
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean(SAVE_RESTORE_CAMERA_STATE_POSITION, false)) {
            return;
        }
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString(SAVE_CAMERA_STATE_POSITION_TAG) : null;
        if (string == null) {
            y.h(TAG, "SAVE_CAMERA_STATE_POSITION is true but SAVE_CAMERA_STATE_POSITION_TAG is not provided");
            return;
        }
        MapboxMap mapboxMap = getMapboxMap();
        if (mapboxMap == null || (cameraState = mapboxMap.getCameraState()) == null) {
            return;
        }
        Point center = cameraState.getCenter();
        mrj mrjVar = new mrj(center.latitude(), center.longitude(), cameraState.getZoom(), cameraState.getPitch());
        getMapCameraStatePreferenceDelegate().b(string, mrjVar);
        y.e(TAG, "Saved camera state to preferences with tag '" + string + "': " + mrjVar);
    }

    private final void saveOverlayInstanceState(Bundle outState) {
        fio fioVar = this.overlayMapController;
        if (fioVar != null) {
            List listR3 = fioVar.R3();
            ArrayList arrayList = new ArrayList(jz4.q(10, listR3));
            Iterator it = listR3.iterator();
            while (it.hasNext()) {
                arrayList.add(((qlo) it.next()).key());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            y.a(TAG, "saveOverlayInstanceState: " + strArr);
            outState.putStringArray(SAVE_APPLIED_OVERLAYS, strArr);
            MapPageContext mapPageContext = this.overlayTraceMapPageContext;
            if (mapPageContext != null) {
                getViewModel().I6(listR3, y9a.b, mapPageContext);
            }
        }
    }

    /* JADX INFO: renamed from: scaleBarTopPadding-Mqa7AV8, reason: not valid java name */
    private final float m54scaleBarTopPaddingMqa7AV8(int topInsetPx) {
        g7 g7Var = getViewModel().i;
        return u8o.D(Float.valueOf(Math.max(Float.valueOf(((Resources) g7Var.c).getDimension(((l24) g7Var.b).f.intValue())).floatValue(), topInsetPx)));
    }

    private final void setMapDebugging() {
        gxj viewModel = getViewModel();
        if (((Boolean) viewModel.x.getValue(viewModel, gxj.M1[0])).booleanValue()) {
            MapboxMap mapboxMap = getMapboxMap();
            if (mapboxMap != null) {
                mapboxMap.setDebug(iz4.j(MapDebugOptions.COLLISION, MapDebugOptions.PARSE_STATUS, MapDebugOptions.TILE_BORDERS, MapDebugOptions.TIMESTAMPS), true);
            }
            MapboxMap mapboxMap2 = getMapboxMap();
            if (mapboxMap2 != null) {
                mapboxMap2.subscribeSourceDataLoaded(new ktg((byte) 26));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setMapDebugging$lambda$0(SourceDataLoaded sourceDataLoaded) {
        sourceDataLoaded.getClass();
        String string = sourceDataLoaded.toString();
        string.getClass();
        y.a("MapboxDebugModule", string);
    }

    private final void setMapStyle(Style style) {
        this.mapStyle.setValue(this, $$delegatedProperties[1], style);
    }

    private final void setMapboxMap(MapboxMap mapboxMap) {
        this.mapboxMap.setValue(this, $$delegatedProperties[0], mapboxMap);
    }

    private final void setMaxZoomConstraint() {
        MapboxMap mapboxMap = getMapboxMap();
        if (mapboxMap != null) {
            CameraBoundsOptions cameraBoundsOptionsBuild = new CameraBoundsOptions.Builder().maxZoom(Double.valueOf(MAX_ZOOM_LEVEL)).build();
            cameraBoundsOptionsBuild.getClass();
            mapboxMap.setBounds(cameraBoundsOptionsBuild);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setPanGestureEnabled$lambda$0(boolean z, gle gleVar) {
        gleVar.getClass();
        gleVar.c = z;
        return Unit.a;
    }

    private final void setupTrailOverlayController() {
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new dvj(this, null, (byte) 4), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldShow3dDisclaimer(MapPageContext mapPageContext) {
        return mapPageContext == MapPageContext.SavedMap || mapPageContext == MapPageContext.Trail || mapPageContext == MapPageContext.Activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showMapOptions(sxj event) {
        if (this.mapContentProvider == null || this.overlayMapController == null) {
            y.a(MapControlsFragment.TAG, "MapOverlayContextProvider, MapContentProvider, and OverlayManager are required to show Map Content Picker");
            return;
        }
        long jLongValue = ((Number) getViewModel().s.a.getValue()).longValue();
        itj itjVar = this.mapContentProvider;
        ln1.f0(vbh.B(getLifecycle()), null, null, new mvj(this, jLongValue, itjVar != null ? (b40) ((jtj) itjVar).a.K() : null, event, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final baw showUpsell_delegate$lambda$0(MapDisplayFragment mapDisplayFragment) {
        return (baw) mapDisplayFragment.getShowUpsellLazy$ui().get();
    }

    private static final Unit styleLoaded$lambda$1(vje vjeVar) {
        vjeVar.getClass();
        Feature featureFromGeometry = Feature.fromGeometry(Point.fromLngLat(0.0d, 0.0d));
        featureFromGeometry.getClass();
        vjeVar.d = featureFromGeometry;
        vjeVar.f = "";
        vjeVar.e = null;
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unload3dTerrain() {
        qoj qojVar = this.mapTerrainController;
        Continuation continuation = null;
        if (qojVar != null) {
            gxj viewModel = getViewModel();
            ln1.f0(a930.G(viewModel), null, null, new tzf(viewModel, qojVar, continuation, (byte) 29), 3);
        }
        this.mapTerrainController = null;
    }

    private final void updateMapReady(boolean mapReady) {
        if (!mapReady) {
            setMapStyle(null);
            this.lastAppliedPuckDrawable = null;
        }
        gxj viewModel = getViewModel();
        viewModel.getClass();
        ln1.f0(a930.G(viewModel), null, null, new tvj(viewModel, mapReady, (Continuation) null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateTargetFps-0hHLa6U, reason: not valid java name */
    public final void m55updateTargetFps0hHLa6U(MapView mapView, int i) {
        mapView.setMaximumFps(i);
    }

    @Override // com.qazaqtour.infra.ui.compose.fragment.ComposeFragment
    public void Content(rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1386678340);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            uhl uhlVarD0 = ut3.d0(getViewModel().T, wceVar, 0);
            uhl uhlVarD1 = ut3.d0(getViewModel().G1, wceVar, 0);
            o7l o7lVarD = phw.d(l7l.b, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.N());
            q2q q2qVarP = wceVar.P();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            List list = igk.a;
            boolean zJ = wceVar.j(this);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new gzh(this, (byte) 27);
                wceVar.R0(objO0);
            }
            Function1 function1 = (Function1) objO0;
            boolean zJ2 = wceVar.j(this);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new aaj(this, (byte) 6);
                wceVar.R0(objO1);
            }
            ftj.a.c(function1, (Function1) ((dfh) objO1), Content$lambda$0(uhlVarD0), Content$lambda$1(uhlVarD1), getMapContent(), getLayerPositionedContent(), wceVar, 0);
            DebugZoomLevel(fk3.a, wceVar, ((i2 << 3) & SyslogConstants.LOG_ALERT) | 6);
            wceVar.z();
            fio fioVar = this.overlayMapController;
            Continuation continuation = null;
            List listR3 = fioVar != null ? fioVar.R3() : null;
            boolean zJ3 = wceVar.j(this);
            Object objO2 = wceVar.o0();
            if (zJ3 || objO2 == pk5Var) {
                objO2 = new vuj(this, continuation, b);
                wceVar.R0(objO2);
            }
            isg.k(wceVar, listR3, (Function2) objO2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(this, i, (byte) 18);
        }
    }

    public c6x getAppliedOverlayFlow() {
        return this._appliedOverlayFlow;
    }

    public final kr1 getApplyMapCameraBounds$ui() {
        kr1 kr1Var = this.applyMapCameraBounds;
        if (kr1Var != null) {
            return kr1Var;
        }
        Intrinsics.l("applyMapCameraBounds");
        throw null;
    }

    public final lr1 getApplyMapFlyToAnimation$ui() {
        lr1 lr1Var = this.applyMapFlyToAnimation;
        if (lr1Var != null) {
            return lr1Var;
        }
        Intrinsics.l("applyMapFlyToAnimation");
        throw null;
    }

    public final n64 getCancelInFlightLongPressPanUseCase$ui() {
        n64 n64Var = this.cancelInFlightLongPressPanUseCase;
        if (n64Var != null) {
            return n64Var;
        }
        Intrinsics.l("cancelInFlightLongPressPanUseCase");
        throw null;
    }

    public final zg8 getDebugZoomLevelEnabledFlowUseCase() {
        zg8 zg8Var = this.debugZoomLevelEnabledFlowUseCase;
        if (zg8Var != null) {
            return zg8Var;
        }
        Intrinsics.l("debugZoomLevelEnabledFlowUseCase");
        throw null;
    }

    public final vme getGetClickableFeaturesUseCase$ui() {
        vme vmeVar = this.getClickableFeaturesUseCase;
        if (vmeVar != null) {
            return vmeVar;
        }
        Intrinsics.l("getClickableFeaturesUseCase");
        throw null;
    }

    public final zwe getGetTappedRouteSegmentIndexUseCase$ui() {
        zwe zweVar = this.getTappedRouteSegmentIndexUseCase;
        if (zweVar != null) {
            return zweVar;
        }
        Intrinsics.l("getTappedRouteSegmentIndexUseCase");
        throw null;
    }

    public final gmf getHeatmapFilterProvider() {
        gmf gmfVar = this.heatmapFilterProvider;
        if (gmfVar != null) {
            return gmfVar;
        }
        Intrinsics.l("heatmapFilterProvider");
        throw null;
    }

    public final io6 getIoDispatcher$ui() {
        io6 io6Var = this.ioDispatcher;
        if (io6Var != null) {
            return io6Var;
        }
        Intrinsics.l("ioDispatcher");
        throw null;
    }

    public Function2<tth, List<String>, Unit> getLayerPositionedContent() {
        return (Function2) this.layerPositionedContent.getValue();
    }

    public final io6 getMainDispatcher$ui() {
        io6 io6Var = this.mainDispatcher;
        if (io6Var != null) {
            return io6Var;
        }
        Intrinsics.l("mainDispatcher");
        throw null;
    }

    @Override // defpackage.pvj
    public ycd getMapBoundsChangeFlow() {
        return getNonNorthOrientedBoundsChange$ui();
    }

    public final nrj getMapCameraStatePreferenceDelegate() {
        nrj nrjVar = this.mapCameraStatePreferenceDelegate;
        if (nrjVar != null) {
            return nrjVar;
        }
        Intrinsics.l("mapCameraStatePreferenceDelegate");
        throw null;
    }

    public Function2<rk5, Integer, Unit> getMapContent() {
        return (Function2) this.mapContent.getValue();
    }

    /* JADX INFO: renamed from: getMapContentProvider$ui, reason: from getter */
    public final itj getMapContentProvider() {
        return this.mapContentProvider;
    }

    public final g2k getMapLayerMenuExtrasRepository() {
        g2k g2kVar = this.mapLayerMenuExtrasRepository;
        if (g2kVar != null) {
            return g2kVar;
        }
        Intrinsics.l("mapLayerMenuExtrasRepository");
        throw null;
    }

    public qgn<wak> getMapSelectionObservable() {
        return getMapSelectionSource$ui().a();
    }

    public lhx getMapSelectionRequest() {
        return getMapSelectionSource$ui().b;
    }

    public final xak getMapSelectionSource$ui() {
        xak xakVar = this.mapSelectionSource;
        if (xakVar != null) {
            return xakVar;
        }
        Intrinsics.l("mapSelectionSource");
        throw null;
    }

    public final iek getMapViewBoundInsetsFlow$ui() {
        iek iekVar = this.mapViewBoundInsetsFlow;
        if (iekVar != null) {
            return iekVar;
        }
        Intrinsics.l("mapViewBoundInsetsFlow");
        throw null;
    }

    public qgn<Double> getMapZoomObservable() {
        x93 x93Var = this.mapZoomSubject;
        x93Var.getClass();
        return new nhn(x93Var, (byte) 1);
    }

    public final rhl getNonNorthOrientedBoundsChange$ui() {
        rhl rhlVar = this.nonNorthOrientedBoundsChange;
        if (rhlVar != null) {
            return rhlVar;
        }
        Intrinsics.l("nonNorthOrientedBoundsChange");
        throw null;
    }

    public final kho getOverlayFactory$ui() {
        kho khoVar = this.overlayFactory;
        if (khoVar != null) {
            return khoVar;
        }
        Intrinsics.l("overlayFactory");
        throw null;
    }

    public final cko getOverlaySelectedTimeProvider() {
        cko ckoVar = this.overlaySelectedTimeProvider;
        if (ckoVar != null) {
            return ckoVar;
        }
        Intrinsics.l("overlaySelectedTimeProvider");
        throw null;
    }

    @Override // defpackage.pvj
    public List<qlo> getOverlays() {
        fio fioVar = this.overlayMapController;
        return fioVar != null ? fioVar.R3() : y9a.b;
    }

    public final l getShowMapOptionsBottomSheetDialog$ui() {
        l lVar = this.showMapOptionsBottomSheetDialog;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.l("showMapOptionsBottomSheetDialog");
        throw null;
    }

    public final wvh getShowUpsellLazy$ui() {
        wvh wvhVar = this.showUpsellLazy;
        if (wvhVar != null) {
            return wvhVar;
        }
        Intrinsics.l("showUpsellLazy");
        throw null;
    }

    public final g4y getSystemTimeProvider$ui() {
        g4y g4yVar = this.systemTimeProvider;
        if (g4yVar != null) {
            return g4yVar;
        }
        Intrinsics.l("systemTimeProvider");
        throw null;
    }

    /* JADX INFO: renamed from: isFlyingToFlow, reason: from getter */
    public c6x getIsFlyingToFlow() {
        return this.isFlyingToFlow;
    }

    @Override // com.qazaqtour.infra.ui.compose.fragment.ComposeFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            y.e(TAG, "Setting saved camera position");
            Serializable serializable = savedInstanceState.getSerializable(SAVE_STATE_CAMERA_POSITION);
            this.savedCameraPosition = serializable instanceof CameraOptions ? (CameraOptions) serializable : null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        updateMapReady(false);
        fio fioVar = this.overlayMapController;
        Continuation continuation = null;
        if (fioVar != null) {
            LinkedHashSet linkedHashSet = fioVar.g;
            ArrayList arrayList = new ArrayList();
            for (Object obj : linkedHashSet) {
                if (obj instanceof smf) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((smf) it.next()).b();
            }
            gxj viewModel = getViewModel();
            ln1.f0(a930.G(viewModel), null, null, new tzf(viewModel, fioVar, continuation, (byte) 28), 3);
        }
        this.overlayMapController = null;
        gxj viewModel2 = getViewModel();
        viewModel2.getClass();
        ln1.f0(a930.G(viewModel2), null, null, new q1d(viewModel2, continuation, (byte) 18), 3);
        super.onDestroyView();
    }

    @v39
    public void onLocationSourceReady(ycd locationSelectedFlow) {
        locationSelectedFlow.getClass();
        gxj viewModel = getViewModel();
        CopyOnWriteArrayList copyOnWriteArrayList = viewModel.C;
        ArrayList arrayList = new ArrayList();
        for (Object obj : copyOnWriteArrayList) {
            if (obj instanceof n9j) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            viewModel.M6((n9j) it.next());
        }
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
        Resources resources = requireContext().getResources();
        resources.getClass();
        n9j n9jVar = new n9j(locationSelectedFlow, resources, getMapSelectionSource$ui(), w7iVarB);
        y.a(TAG, "onLocationSourceReady: " + n9jVar);
        getViewModel().B6(a.c(n9jVar), null);
    }

    public final void onMapReady(MapView mapView, double currentZoom, boolean isUpdate) {
        String tag;
        mapView.getClass();
        this.mapView = mapView;
        setMapboxMap(mapView.getMapboxMapDeprecated());
        setMapDebugging();
        restoreCameraPositionFromLastState(currentZoom, isUpdate);
        setMaxZoomConstraint();
        addMapListeners();
        Continuation continuation = null;
        configureAttributionAndLogoPlugins$default(this, 0, 1, null);
        setupTrailOverlayController();
        gxj viewModel = getViewModel();
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null || (tag = parentFragment.getTag()) == null) {
            tag = TAG;
        }
        String str = tag;
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        viewModel.getClass();
        y.a("MapDisplayFragmentViewModel", "postViewCreatedSetup");
        ln1.f0(a930.G(viewModel), null, null, new ik2(viewModel, null), 3);
        jhk jhkVar = viewModel.j;
        jhkVar.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new ed1(viewLifecycleOwner, jhkVar, str, continuation, (byte) 9), 3);
        byte b = 2;
        uq50.O(new ced(new yyf(jhkVar.f, b), new svj(viewModel, continuation, b), b), vbh.B(viewLifecycleOwner.getLifecycle()));
        observeCameraChanges();
        observeUiStateAndEvents();
    }

    public void onOverlayLocationSourceReady(ycd locationSelectedFlow) {
        locationSelectedFlow.getClass();
        gxj viewModel = getViewModel();
        CopyOnWriteArrayList copyOnWriteArrayList = viewModel.C;
        ArrayList arrayList = new ArrayList();
        for (Object obj : copyOnWriteArrayList) {
            if (obj instanceof cio) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            viewModel.M6((cio) it.next());
        }
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
        Resources resources = requireContext().getResources();
        resources.getClass();
        cio cioVar = new cio(locationSelectedFlow, resources, getMapSelectionSource$ui(), w7iVarB);
        y.a(TAG, "onOverlayLocationSourceReady: " + cioVar);
        getViewModel().B6(a.c(cioVar), null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        gxj viewModel = getViewModel();
        viewModel.getClass();
        byte b = 2;
        ln1.f0(a930.G(viewModel), null, null, new uwf(viewModel, null, b), 3);
        gxj viewModel2 = getViewModel();
        viewModel2.H.invoke();
        viewModel2.H = new a8j(b);
        getViewModel().e.c();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        CameraState cameraState;
        outState.getClass();
        super.onSaveInstanceState(outState);
        g7 g7Var = getViewModel().i;
        g7Var.getClass();
        f44 f44Var = ((jrj) ((e6x) g7Var.e).getValue()).k;
        outState.putString("cameraOrientationState", f44Var.getClass().getSimpleName());
        if (f44Var instanceof y34) {
            Object obj = ((y34) f44Var).a;
            if (!Intrinsics.f(obj, moj.b) && !Intrinsics.f(obj, noj.b)) {
                if (obj instanceof ManualCameraMode$Location) {
                    outState.putParcelable("ManualCameraModeLocation", (Parcelable) obj);
                } else {
                    if (!(obj instanceof ManualCameraMode$Bounds)) {
                        k530.a();
                        return;
                    }
                    outState.putParcelable("ManualCameraModeBounds", (Parcelable) obj);
                }
            }
        } else if (f44Var instanceof z34) {
            CoordinateBounds coordinateBounds = ((z34) f44Var).a;
            outState.putDouble("MapContentBoundsNeLat", coordinateBounds.getNortheast().latitude());
            outState.putDouble("MapContentBoundsNeLon", coordinateBounds.getNortheast().longitude());
            outState.putDouble("MapContentBoundsSwLat", coordinateBounds.getSouthwest().latitude());
            outState.putDouble("MapContentBoundsSwLon", coordinateBounds.getSouthwest().longitude());
        } else if (f44Var instanceof a44) {
            a44 a44Var = (a44) f44Var;
            outState.putDouble("MapContentBoundsNeLat", a44Var.d().getNortheast().latitude());
            outState.putDouble("MapContentBoundsNeLon", a44Var.d().getNortheast().longitude());
            outState.putDouble("MapContentBoundsSwLat", a44Var.d().getSouthwest().latitude());
            outState.putDouble("MapContentBoundsSwLon", a44Var.d().getSouthwest().longitude());
        } else if (!(f44Var instanceof b44) && !(f44Var instanceof x34) && !f44Var.equals(d44.a) && !f44Var.equals(e44.a)) {
            k530.a();
            return;
        }
        Unit unit = Unit.a;
        MapboxMap mapboxMap = getMapboxMap();
        CameraOptions cameraOptions$default = null;
        if (mapboxMap != null && (cameraState = mapboxMap.getCameraState()) != null) {
            cameraOptions$default = ExtensionUtils.toCameraOptions$default(cameraState, null, 1, null);
        }
        outState.putSerializable(SAVE_STATE_CAMERA_POSITION, cameraOptions$default);
        saveOverlayInstanceState(outState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        getViewModel().F6(true);
        saveCameraPosition();
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        view.getClass();
        super.onViewCreated(view, savedInstanceState);
        y.a(TAG, "onViewCreated");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        gxj viewModel = getViewModel();
        viewModel.getClass();
        if (savedInstanceState != null) {
            ln1.f0(a930.G(viewModel), null, null, new lki((Object) viewModel, (Object) savedInstanceState, (Continuation) null, (byte) 27), 3);
        }
        restoreSavedOverlays(savedInstanceState);
    }

    @Override // defpackage.pvj
    /* JADX INFO: renamed from: pixelForCoordinate-x-9fifI, reason: not valid java name */
    public z1o mo56pixelForCoordinatex9fifI(vie coordinate) {
        coordinate.getClass();
        MapboxMap mapboxMap = getMapboxMap();
        if (mapboxMap == null) {
            return null;
        }
        ScreenCoordinate screenCoordinatePixelForCoordinate = mapboxMap.pixelForCoordinate(tsi.R(coordinate));
        float x = (float) screenCoordinatePixelForCoordinate.getX();
        return new z1o((((long) Float.floatToRawIntBits((float) screenCoordinatePixelForCoordinate.getY())) & 4294967295L) | (Float.floatToRawIntBits(x) << 32));
    }

    public final void setApplyMapCameraBounds$ui(kr1 kr1Var) {
        kr1Var.getClass();
        this.applyMapCameraBounds = kr1Var;
    }

    public final void setApplyMapFlyToAnimation$ui(lr1 lr1Var) {
        lr1Var.getClass();
        this.applyMapFlyToAnimation = lr1Var;
    }

    public final void setCancelInFlightLongPressPanUseCase$ui(n64 n64Var) {
        n64Var.getClass();
        this.cancelInFlightLongPressPanUseCase = n64Var;
    }

    public final void setDebugZoomLevelEnabledFlowUseCase(zg8 zg8Var) {
        zg8Var.getClass();
        this.debugZoomLevelEnabledFlowUseCase = zg8Var;
    }

    public final void setGetClickableFeaturesUseCase$ui(vme vmeVar) {
        vmeVar.getClass();
        this.getClickableFeaturesUseCase = vmeVar;
    }

    public final void setGetTappedRouteSegmentIndexUseCase$ui(zwe zweVar) {
        zweVar.getClass();
        this.getTappedRouteSegmentIndexUseCase = zweVar;
    }

    public final void setHeatmapFilterProvider(gmf gmfVar) {
        gmfVar.getClass();
        this.heatmapFilterProvider = gmfVar;
    }

    public final void setIoDispatcher$ui(io6 io6Var) {
        io6Var.getClass();
        this.ioDispatcher = io6Var;
    }

    @Override // defpackage.pvj
    public void setLayerPositionedContent(Function2<? super tth, ? super List<String>, Unit> function2) {
        this.layerPositionedContent.setValue(function2);
    }

    public final void setMainDispatcher$ui(io6 io6Var) {
        io6Var.getClass();
        this.mainDispatcher = io6Var;
    }

    public final void setMapCameraStatePreferenceDelegate(nrj nrjVar) {
        nrjVar.getClass();
        this.mapCameraStatePreferenceDelegate = nrjVar;
    }

    @Override // defpackage.pvj
    public void setMapContent(Function2<? super rk5, ? super Integer, Unit> function2) {
        this.mapContent.setValue(function2);
    }

    public final void setMapContentProvider$ui(itj itjVar) {
        this.mapContentProvider = itjVar;
    }

    public final void setMapLayerMenuExtrasRepository(g2k g2kVar) {
        g2kVar.getClass();
        this.mapLayerMenuExtrasRepository = g2kVar;
    }

    public final void setMapSelectionSource$ui(xak xakVar) {
        xakVar.getClass();
        this.mapSelectionSource = xakVar;
    }

    public final void setMapViewBoundInsetsFlow$ui(iek iekVar) {
        iekVar.getClass();
        this.mapViewBoundInsetsFlow = iekVar;
    }

    public final void setNonNorthOrientedBoundsChange$ui(rhl rhlVar) {
        rhlVar.getClass();
        this.nonNorthOrientedBoundsChange = rhlVar;
    }

    public final void setOverlayFactory$ui(kho khoVar) {
        khoVar.getClass();
        this.overlayFactory = khoVar;
    }

    public final void setOverlaySelectedTimeProvider(cko ckoVar) {
        ckoVar.getClass();
        this.overlaySelectedTimeProvider = ckoVar;
    }

    @Override // defpackage.pvj
    public void setOverlays(List<? extends qlo> overlayTypes, MapPageContext mapPageContext) {
        overlayTypes.getClass();
        this.overlayTraceMapPageContext = mapPageContext;
        fio fioVar = this.overlayMapController;
        List listR3 = fioVar != null ? fioVar.R3() : null;
        fio fioVar2 = this.overlayMapController;
        if (fioVar2 != null) {
            fioVar2.f(overlayTypes);
        }
        if (!overlayTypes.equals(listR3)) {
            clearSelections(false);
            if (mapPageContext != null) {
                gxj viewModel = getViewModel();
                if (listR3 == null) {
                    listR3 = y9a.b;
                }
                viewModel.I6(listR3, overlayTypes, mapPageContext);
            }
        }
        e6x e6xVar = (e6x) this._appliedOverlayFlow;
        e6xVar.getClass();
        e6xVar.m(null, overlayTypes);
        getViewModel().O6(overlayTypes);
    }

    @Override // defpackage.pvj
    public void setPanGestureEnabled(boolean enabled) {
        MapView mapView = this.mapView;
        if (mapView != null) {
            ((fle) ut3.t0(mapView)).p(new vj2(enabled, (byte) 9));
        }
    }

    public final void setShowMapOptionsBottomSheetDialog$ui(l lVar) {
        lVar.getClass();
        this.showMapOptionsBottomSheetDialog = lVar;
    }

    public final void setShowUpsellLazy$ui(wvh wvhVar) {
        wvhVar.getClass();
        this.showUpsellLazy = wvhVar;
    }

    public final void setSystemTimeProvider$ui(g4y g4yVar) {
        g4yVar.getClass();
        this.systemTimeProvider = g4yVar;
    }

    public final void styleLoaded(Style style) {
        StyleObjectInfo styleObjectInfoPrevious;
        y.a(TAG, "styleLoaded: mapStyle: " + (getMapStyle() != null) + ", mapboxMap: " + (getMapboxMap() != null));
        try {
            Style mapStyle = getMapStyle();
            updateMapReady(false);
            if (mapStyle != null) {
                Iterator it = getViewModel().C.iterator();
                while (it.hasNext()) {
                    ((wtj) it.next()).a(mapStyle);
                }
            }
            if (style != null && getView() != null) {
                new s5d((byte) 2);
                gvp gvpVar = new gvp(TAG, "Map configuration");
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
                lgjVar.f(gvpVar);
                MapView mapView = this.mapView;
                if (mapView != null) {
                    mapView.setVisibility(0);
                }
                handleOfflineBasePattern(style);
                vje vjeVar = new vje("divider_source");
                styleLoaded$lambda$1(vjeVar);
                vjeVar.a().b(style);
                List<StyleObjectInfo> styleLayers = style.getStyleLayers();
                ListIterator<StyleObjectInfo> listIterator = styleLayers.listIterator(styleLayers.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        styleObjectInfoPrevious = null;
                        break;
                    }
                    styleObjectInfoPrevious = listIterator.previous();
                } while (!Intrinsics.f(styleObjectInfoPrevious.getId(), "mapbox-location-indicator-layer"));
                if (styleObjectInfoPrevious != null) {
                    vbh.c(style, new ayx("content_map_divider", "divider_source"), "mapbox-location-indicator-layer");
                    vbh.c(style, new ayx("recorder_map_divider", "divider_source"), "mapbox-location-indicator-layer");
                    vbh.c(style, new ayx("overlay_map_divider", "divider_source"), "mapbox-location-indicator-layer");
                } else {
                    new ayx("content_map_divider", "divider_source").c(style, null);
                    new ayx("recorder_map_divider", "divider_source").c(style, null);
                    new ayx("overlay_map_divider", "divider_source").c(style, null);
                }
                y.a(TAG, "applyStyleToMap: map divider layers added");
                ((ykg) lgjVar.o()).g(gvpVar, new ruw("Map style loaded", gvpVar.asSpanRoot()), hvw.a("Map style loaded"));
                String str = StringsKt.T("") ? null : "";
                if (str != null) {
                    ((ykg) lgjVar.o()).g(gvpVar, new ruw(str, gvpVar.asSpanRoot()), hvw.a(str));
                }
                lgjVar.c(gvpVar);
                setMapStyle(style);
                updateMapReady(true);
                getViewModel().E6();
            }
        } catch (MapboxStyleException e) {
            y.h(TAG, "styleLoaded: style invalidated during setup: " + e.getMessage());
        }
    }

    public void tileLayerSelected(String mapLayerUid) {
        i43 i43Var;
        i43[] i43VarArrValues = i43.values();
        int length = i43VarArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i43Var = null;
                break;
            }
            i43Var = i43VarArrValues[i];
            if (Intrinsics.f(i43Var.getLayerUid(), mapLayerUid)) {
                break;
            } else {
                i++;
            }
        }
        if (i43Var != null) {
            getViewModel().N6(i43Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.pvj
    public Object waitForMapCameraIdle(Continuation<? super Unit> continuation) {
        ovj ovjVar;
        if (continuation instanceof ovj) {
            ovjVar = (ovj) continuation;
            int i = ovjVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ovjVar.j = i - Level.ALL_INT;
            } else {
                ovjVar = new ovj(this, continuation);
            }
        } else {
            ovjVar = new ovj(this, continuation);
        }
        Object obj = ovjVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ovjVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            nw3 nw3VarI = cn1.i(this.cameraChangeSubject);
            vu9 vu9Var = wu9.c;
            long jH0 = bb20.H0(CAMERA_CHANGE_DEBOUNCE_MILLIS, cv9.MILLISECONDS);
            l8i viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
            ovjVar.j = 1;
            if (aij.S(nw3VarI, jH0, w7iVarB, ovjVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        y.a(TAG, "map camera has idled");
        return Unit.a;
    }

    public static /* synthetic */ void getIoDispatcher$ui$annotations() {
    }

    public static /* synthetic */ void getMainDispatcher$ui$annotations() {
    }
}
