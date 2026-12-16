use std::{env, thread, time::Duration};

const LATEST_RELEASE_API: &str =
    "https://api.github.com/repos/muhammadflash2005-beep/VEYLO/releases/latest";

fn is_newer(candidate: &str, installed: &str) -> bool {
    let parse = |value: &str| -> Vec<u64> {
        value.trim_start_matches('v')
            .split('.')
            .map(|part| part.split('-').next().unwrap_or("0").parse().unwrap_or(0))
            .collect()
    };
    let a = parse(candidate);
    let b = parse(installed);
    for index in 0..a.len().max(b.len()) {
        let left = *a.get(index).unwrap_or(&0);
        let right = *b.get(index).unwrap_or(&0);
        if left != right { return left > right; }
    }
    false
}

fn check_for_updates() {
    let response = ureq::get(LATEST_RELEASE_API)
        .set("User-Agent", "VEYLO-Host-Agent")
        .set("Accept", "application/vnd.github+json")
        .call();

    match response {
        Ok(response) => match response.into_json::<serde_json::Value>() {
            Ok(release) => {
                let latest = release["tag_name"].as_str().unwrap_or("").trim_start_matches('v');
                let page = release["html_url"].as_str().unwrap_or("");
                let current = env!("CARGO_PKG_VERSION");
                if latest.is_empty() || !page.starts_with("https://github.com/") {
                    eprintln!("Update check returned incomplete release information.");
                } else if is_newer(latest, current) {
                    println!("VEYLO update available: {latest} (installed: {current})");
                    println!("Download and review the release: {page}");
                    println!("Verify SHA256SUMS.txt before replacing the host-agent files.");
                } else {
                    println!("VEYLO Host Agent is up to date ({current}).");
                }
            }
            Err(error) => eprintln!("Could not parse update information: {error}"),
        },
        Err(error) => eprintln!("Update check failed: {error}"),
    }
}

fn main() {
    let args: Vec<String> = env::args().collect();
    if args.iter().any(|arg| arg == "--version") {
        println!("VEYLO Host Agent {}", env!("CARGO_PKG_VERSION"));
        return;
    }
    if args.iter().any(|arg| arg == "--update-check") {
        check_for_updates();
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
