package com.ankai.cardvr.p024ui;

import com.die2ff.usbcam.R;

import android.content.res.Resources;
import android.os.AsyncTask;
import android.util.Log;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.ankai.coredvr.DvrStatus;
import com.ankai.coredvr.MediaItem;
import com.ankai.dvr.service.ProxyService;
import java.util.List;
import p000a.p004b.p005a.AbstractHandlerC0001a;
import p000a.p004b.p006b.p007c.C0009c;
import p000a.p004b.p006b.p007c.EnumC0007a;
import p000a.p004b.p006b.p007c.EnumC0011e;
import p000a.p004b.p006b.p008d.C0015d;
import p000a.p004b.p006b.p008d.C0016e;
import p000a.p004b.p006b.p008d.C0017f;
import p000a.p004b.p006b.p011f.C0080m;
import p000a.p004b.p006b.p011f.p012n.ViewOnClickListenerC0091k;
import p000a.p004b.p017d.InterfaceC0105d;
import p000a.p004b.p019e.p022c.C0157h;

/* JADX INFO: loaded from: classes.dex */
public class PlayingActivity extends BaseActivity implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: f */
    public int f438f;

    /* JADX INFO: renamed from: g */
    public EnumC0011e f439g;

    /* JADX INFO: renamed from: h */
    public List<MediaItem> f440h;

    /* JADX INFO: renamed from: i */
    public int f441i;

    /* JADX INFO: renamed from: j */
    public List<MediaItem> f442j;

    /* JADX INFO: renamed from: k */
    public ImageView f443k;

    /* JADX INFO: renamed from: l */
    public ImageView f444l;

    /* JADX INFO: renamed from: m */
    public TextView f445m;

    /* JADX INFO: renamed from: n */
    public FrameLayout f446n;

    /* JADX INFO: renamed from: o */
    public TextView f447o;

    /* JADX INFO: renamed from: p */
    public TextView f448p;

    /* JADX INFO: renamed from: q */
    public SeekBar f449q;

    /* JADX INFO: renamed from: r */
    public boolean f450r;

    /* JADX INFO: renamed from: s */
    public boolean f451s;

    /* JADX INFO: renamed from: t */
    public Runnable f452t = new Runnable() { // from class: a.b.b.f.k
        @Override // java.lang.Runnable
        public final void run() {
            PlayingActivity.this.m516o();
        }
    };

    /* JADX INFO: renamed from: u */
    public Runnable f453u = new Runnable() { // from class: a.b.b.f.l
        @Override // java.lang.Runnable
        public final void run() {
            PlayingActivity.this.m517p();
        }
    };

    /* JADX INFO: renamed from: v */
    public ViewOnClickListenerC0091k.a f454v = new ViewOnClickListenerC0091k.a() { // from class: a.b.b.f.j
        @Override // p000a.p004b.p006b.p011f.p012n.ViewOnClickListenerC0091k.a
        /* JADX INFO: renamed from: a */
        public final void mo207a(Object obj) {
            PlayingActivity.this.m514a(obj);
        }
    };

    /* JADX INFO: renamed from: w */
    public SurfaceView f455w;

    /* JADX INFO: renamed from: com.ankai.cardvr.ui.PlayingActivity$a */
    public class AsyncTaskC0188a extends AsyncTask<Void, String, Void> {

        /* JADX INFO: renamed from: a */
        public EnumC0007a f456a;

        public AsyncTaskC0188a(EnumC0007a enumC0007a) {
            this.f456a = enumC0007a;
        }

        @Override // android.os.AsyncTask
        public Void doInBackground(Void[] voidArr) {
            if (PlayingActivity.this.f441i >= PlayingActivity.this.f440h.size()) {
                return null;
            }
            try {
                Thread.sleep(200L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (PlayingActivity.this.m471l()) {
                PlayingActivity playingActivity = PlayingActivity.this;
                MediaItem mediaItem = playingActivity.f440h.get(playingActivity.f441i);
                PlayingActivity.this.f440h.remove(mediaItem);
                C0015d c0015dM122b = C0015d.m122b();
                PlayingActivity playingActivity2 = PlayingActivity.this;
                c0015dM122b.m130c(playingActivity2.f438f, playingActivity2.f439g);
                int iOrdinal = this.f456a.ordinal();
                if (iOrdinal == 0) {
                    publishProgress(PlayingActivity.this.getString(R.string.title_unlock) + " '" + mediaItem.m650d() + "' ");
                    ProxyService.m695c().mo57d(mediaItem);
                    C0015d.m122b().m128a(PlayingActivity.this.f442j, mediaItem);
                    C0015d.m122b().m130c(PlayingActivity.this.f438f, EnumC0011e.UNLOCK);
                } else if (iOrdinal == 1) {
                    publishProgress(PlayingActivity.this.getString(R.string.title_lock) + " '" + mediaItem.m650d() + "' ");
                    ProxyService.m695c().mo39a(mediaItem);
                    C0015d.m122b().m128a(PlayingActivity.this.f442j, mediaItem);
                    C0015d.m122b().m130c(PlayingActivity.this.f438f, EnumC0011e.LOCK);
                } else if (iOrdinal == 2) {
                    publishProgress(PlayingActivity.this.getString(R.string.title_delete) + " '" + mediaItem.m650d() + "' ");
                    ProxyService.m695c().mo48b(mediaItem);
                }
            }
            try {
                Thread.sleep(50L);
                return null;
            } catch (InterruptedException e2) {
                e2.printStackTrace();
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Void r3) {
            Log.d("app", "Playing->onPostExecute");
            C0017f.m135b().m141a(PlayingActivity.this);
            PlayingActivity playingActivity = PlayingActivity.this;
            if (playingActivity.f440h.isEmpty()) {
                playingActivity.finish();
                return;
            }
            int size = playingActivity.f440h.size();
            playingActivity.f441i = ((playingActivity.f441i + size) - 1) % size;
            MediaItem mediaItem = playingActivity.f440h.get(playingActivity.f441i);
            playingActivity.f445m.setText(mediaItem.m650d());
            ProxyService.m695c().mo54c(mediaItem);
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            Log.d("app", "Playing->onPreExecute");
            C0017f.m135b().m136a(PlayingActivity.this, 0);
            PlayingActivity.this.m519r();
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(String[] strArr) {
            C0017f.m135b().m145c(PlayingActivity.this, strArr[0]);
        }
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: c */
    public void mo182c(InterfaceC0105d interfaceC0105d, int i, int i2) {
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: e */
    public void mo188e(InterfaceC0105d interfaceC0105d) {
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: e */
    public void mo190e(InterfaceC0105d interfaceC0105d, String str) {
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: f */
    public void mo191f(InterfaceC0105d interfaceC0105d) {
        this.f450r = true;
        m515a(false);
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: h */
    public void mo196h(InterfaceC0105d interfaceC0105d, String str) {
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: i */
    public void mo197i(InterfaceC0105d interfaceC0105d) {
        this.f450r = false;
        m515a(true);
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity
    /* JADX INFO: renamed from: k */
    public void mo470k() {
        Resources resources;
        int i;
        setContentView(R.layout.activity_playing);
        this.f438f = getIntent().getIntExtra("position", 0);
        this.f439g = EnumC0011e.get(getIntent().getStringExtra("type"));
        this.f440h = C0015d.m122b().m129b(this.f438f, this.f439g);
        this.f441i = C0015d.m122b().m123a(this.f440h, getIntent().getIntExtra("index", 0));
        this.f445m = (TextView) findViewById(R.id.title_tv);
        TextView textView = this.f445m;
        if (this.f438f == 0) {
            resources = getResources();
            i = R.color.forward_txt;
        } else {
            resources = getResources();
            i = R.color.backward_txt;
        }
        textView.setTextColor(resources.getColor(i));
        this.f446n = (FrameLayout) findViewById(R.id.preview_layout);
        findViewById(R.id.back_iv).setOnClickListener(this);
        findViewById(R.id.prev_iv).setOnClickListener(this);
        findViewById(R.id.next_iv).setOnClickListener(this);
        if (this.f439g != EnumC0011e.IMAGE) {
            this.f443k = (ImageView) findViewById(R.id.pp_iv);
            this.f443k.setVisibility(0);
            this.f443k.setOnClickListener(this);
            this.f444l = (ImageView) findViewById(R.id.stop_iv);
            this.f444l.setVisibility(0);
            this.f444l.setOnClickListener(this);
            ProxyService.m695c().mo85y();
            EnumC0011e enumC0011e = this.f439g;
            if (enumC0011e == EnumC0011e.LOCK) {
                this.f442j = C0015d.m122b().m129b(this.f438f, EnumC0011e.UNLOCK);
            } else if (enumC0011e == EnumC0011e.UNLOCK) {
                this.f442j = C0015d.m122b().m129b(this.f438f, EnumC0011e.LOCK);
            }
        }
        View viewFindViewById = findViewById(R.id.delete_iv);
        viewFindViewById.setVisibility(0);
        viewFindViewById.setOnClickListener(this);
        EnumC0011e enumC0011e2 = this.f439g;
        if (enumC0011e2 == EnumC0011e.UNLOCK) {
            View viewFindViewById2 = findViewById(R.id.lock_iv);
            viewFindViewById2.setVisibility(0);
            viewFindViewById2.setOnClickListener(this);
        } else if (enumC0011e2 == EnumC0011e.LOCK) {
            View viewFindViewById3 = findViewById(R.id.unlock_iv);
            viewFindViewById3.setVisibility(0);
            viewFindViewById3.setOnClickListener(this);
        }
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: k */
    public void mo202k(InterfaceC0105d interfaceC0105d, String str) {
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity
    /* JADX INFO: renamed from: m */
    public void mo472m() {
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity
    /* JADX INFO: renamed from: n */
    public void mo473n() {
        C0017f.m135b().m141a(this);
        C0017f.m135b().m144b(this);
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: o */
    public void mo206o(InterfaceC0105d interfaceC0105d) {
        this.f450r = false;
        m515a(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.back_iv /* 2131034121 */:
                finish();
                break;
            case R.id.delete_iv /* 2131034136 */:
                m513a(EnumC0007a.DELETE);
                break;
            case R.id.lock_iv /* 2131034180 */:
                m513a(EnumC0007a.LOCK);
                break;
            case R.id.next_iv /* 2131034190 */:
                m467a(this.f453u);
                int size = this.f440h.size();
                this.f441i = ((this.f441i + size) - 1) % size;
                this.f445m.setText(this.f440h.get(this.f441i).m650d());
                m468a(this.f453u, 500L);
                break;
            case R.id.pp_iv /* 2131034193 */:
                if (!this.f450r) {
                    ProxyService.m695c().mo73l();
                } else {
                    m467a(this.f453u);
                    m468a(this.f453u, 500L);
                }
                break;
            case R.id.prev_iv /* 2131034194 */:
                m467a(this.f453u);
                int size2 = this.f440h.size();
                this.f441i = ((this.f441i + size2) + 1) % size2;
                this.f445m.setText(this.f440h.get(this.f441i).m650d());
                m468a(this.f453u, 500L);
                break;
            case R.id.stop_iv /* 2131034252 */:
                m519r();
                break;
            case R.id.unlock_iv /* 2131034271 */:
                m513a(EnumC0007a.UNLOCK);
                break;
        }
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, android.app.Activity
    public void onPause() {
        this.f455w = null;
        C0157h.m304a(this);
        Object objM695c = ProxyService.m695c();
        if (objM695c instanceof AbstractHandlerC0001a) {
            ((AbstractHandlerC0001a) objM695c).m19e("abandon_audio_focus");
        }
        super.onPause();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        int progress = seekBar.getProgress();
        TextView textView = this.f447o;
        if (textView != null) {
            textView.setText(String.format("%02d:%02d", Integer.valueOf(progress / 60), Integer.valueOf(progress % 60)));
        }
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Object objM695c = ProxyService.m695c();
        if (objM695c instanceof AbstractHandlerC0001a) {
            ((AbstractHandlerC0001a) objM695c).m19e("request_audio_focus");
        }
        SurfaceView surfaceViewM302a = C0157h.m302a(this, this.f446n, new FrameLayout.LayoutParams(-1, -1, 17), new C0080m(this));
        if (surfaceViewM302a != null) {
            this.f455w = surfaceViewM302a;
            boolean zM133a = C0016e.m133a(this, "is_full_screen", C0009c.m95a().f76b > C0009c.m95a().f77c);
            SurfaceView surfaceView = this.f455w;
            if (surfaceView != null) {
                ViewGroup.LayoutParams layoutParams = surfaceView.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                if (!zM133a && C0009c.m95a().f76b != 0 && C0009c.m95a().f77c != 0) {
                    int dimension = ((int) getResources().getDimension(R.dimen.head_size)) + ((int) (this.f449q != null ? getResources().getDimension(R.dimen.tab_size) : 0.0f));
                    int i = C0009c.m95a().f76b;
                    int i2 = ((i * 9) / 16) + (C0009c.m95a().f77c > C0009c.m95a().f76b ? C0009c.m95a().f77c / 5 : 0);
                    if (i2 < C0009c.m95a().f77c - dimension) {
                        layoutParams.width = i;
                        layoutParams.height = i2;
                    }
                }
                this.f455w.setLayoutParams(layoutParams);
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        m467a(this.f452t);
        this.f451s = true;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        ProxyService.m695c().mo60e(seekBar.getProgress());
        m468a(this.f452t, 250L);
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void m517p() {
        if (this.f440h.isEmpty()) {
            return;
        }
        this.f441i = this.f441i < this.f440h.size() ? this.f441i : 0;
        MediaItem mediaItem = this.f440h.get(this.f441i);
        this.f445m.setText(mediaItem.m650d());
        ProxyService.m695c().mo54c(mediaItem);
    }

    /* JADX INFO: renamed from: r */
    public final void m519r() {
        m467a(this.f453u);
        ProxyService.m695c().mo81u();
        SeekBar seekBar = this.f449q;
        if (seekBar != null) {
            seekBar.setMax(0);
            this.f449q.setProgress(0);
            TextView textView = this.f447o;
            if (textView != null) {
                textView.setText("00:00");
            }
            TextView textView2 = this.f448p;
            if (textView2 != null) {
                textView2.setText("00:00");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m515a(boolean z) {
        ImageView imageView = this.f443k;
        if (imageView != null) {
            imageView.setImageResource(z ? R.drawable.pause : R.drawable.play);
        }
        SeekBar seekBar = this.f449q;
        if (seekBar != null) {
            seekBar.setEnabled(!this.f450r);
        }
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity
    /* JADX INFO: renamed from: b */
    public void mo469b(String str) {
        finish();
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: d */
    public void mo186d(InterfaceC0105d interfaceC0105d, int i, int i2) {
        SeekBar seekBar = this.f449q;
        if (seekBar != null) {
            seekBar.setMax(i2);
            TextView textView = this.f448p;
            if (textView != null) {
                textView.setText(String.format("%02d:%02d", Integer.valueOf(i2 / 60), Integer.valueOf(i2 % 60)));
            }
            if (this.f451s) {
                return;
            }
            this.f449q.setProgress(i);
            TextView textView2 = this.f447o;
            if (textView2 != null) {
                textView2.setText(String.format("%02d:%02d", Integer.valueOf(i / 60), Integer.valueOf(i % 60)));
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public /* synthetic */ void m516o() {
        this.f451s = false;
    }

    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m514a(Object obj) {
        new AsyncTaskC0188a((EnumC0007a) obj).execute(new Void[0]);
    }

    /* JADX INFO: renamed from: a */
    public final void m513a(EnumC0007a enumC0007a) {
        if (this.f441i >= this.f440h.size()) {
            return;
        }
        MediaItem mediaItem = this.f440h.get(this.f441i);
        String title;
        int ordinal = enumC0007a.ordinal();
        if (ordinal == 0) {
            title = getString(R.string.title_unlock);
        } else if (ordinal == 1) {
            title = getString(R.string.title_lock);
        } else if (ordinal == 2) {
            title = getString(R.string.title_delete);
        } else {
            return;
        }
        String message = title + " '" + mediaItem.m650d() + "' ?";
        ViewOnClickListenerC0091k dialog = new ViewOnClickListenerC0091k(this, 0.4f, 0.0f, title, message, 0);
        dialog.f224k = this.f454v;
        dialog.f223j = enumC0007a;
        dialog.show();
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo160a(InterfaceC0105d interfaceC0105d) {
        C0017f.m135b().m139a(this, R.string.dvr_device_disconnected, 2000);
        finish();
    }

    @Override // com.ankai.cardvr.p024ui.BaseActivity, p000a.p004b.p017d.p018g.InterfaceC0108a
    /* JADX INFO: renamed from: a */
    public void mo171a(InterfaceC0105d interfaceC0105d, DvrStatus dvrStatus) {
        if (dvrStatus.m639k()) {
            return;
        }
        C0017f.m135b().m139a(this, R.string.tf_card_removed, 2000);
        finish();
    }
}
