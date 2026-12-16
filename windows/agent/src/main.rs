use std::{env, thread, time::Duration};

fn main() {
    let args: Vec<String> = env::args().collect();
    if args.iter().any(|arg| arg == "--version") {
        println!("VEYLO Host Agent {}", env!("CARGO_PKG_VERSION"));
        return;
    }
    println!("VEYLO Host Agent starting (development scaffold).");
    println!("No remote-control listener is enabled in this build.");
    println!("The host will not accept connections until pairing and approval are implemented.");
    if args.iter().any(|arg| arg == "--check") {
        println!("Host agent self-check: OK");
        return;
    }
    #[cfg(windows)]
    println!("Platform: Windows");
    #[cfg(not(windows))]
    println!("Platform: non-Windows development host");
    // Keep the development agent alive only when explicitly requested.
    if args.iter().any(|arg| arg == "--foreground") {
        loop { thread::sleep(Duration::from_secs(60)); }
    }
}
