package com.umain.cyberpunk.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class ToolRepository {
    fun getToolSections(): Flow<List<ToolSectionModel>> =
        flow {
            emit(toolsData)
        }.flowOn(Dispatchers.Default)

    private val toolsData =
        listOf(
            ToolSectionModel(
                'A',
                listOf(
                    Tool("aircrack-ng", listOf("\$ airodump-ng", "\$ aircrack-ng", "\$ aireplay-ng")),
                    Tool("amass", listOf("\$ amass enum -d target.com", "\$ amass intel")),
                    Tool("apktool", listOf("\$ apktool d app.apk", "\$ apktool b")),
                ),
            ),
            ToolSectionModel(
                'B',
                listOf(
                    Tool("binwalk", listOf("\$ binwalk firmware.bin", "\$ binwalk -e file.bin")),
                    Tool("burpsuite", listOf("\$ burpsuite", "\$ burp-proxy")),
                    Tool("beef-xss", listOf("\$ beef-xss", "\$ beef-xss-console")),
                ),
            ),
            ToolSectionModel(
                'C',
                listOf(
                    Tool("commix", listOf("\$ commix --url=\"target.com\"", "\$ commix --wizard")),
                    Tool("crunch", listOf("\$ crunch 8 8 -t @@@@%%%", "\$ crunch 6 10 -o wordlist.txt")),
                    Tool("checksec", listOf("\$ checksec --file=binary", "\$ checksec --dir=/bin")),
                ),
            ),
            ToolSectionModel(
                'H',
                listOf(
                    Tool("hashcat", listOf("\$ hashcat -m 0 -a 0 hash.txt wordlist.txt", "\$ hashcat -m 1000 ntlm.hash")),
                    Tool("hydra", listOf("\$ hydra -l admin -P pass.txt ssh://target.com", "\$ hydra -L users.txt ftp://192.168.1.1")),
                    Tool("hping3", listOf("\$ hping3 -S target.com -p 80", "\$ hping3 --flood target.com")),
                ),
            ),
            ToolSectionModel(
                'M',
                listOf(
                    Tool("metasploit-framework", listOf("\$ msfconsole", "\$ msfvenom -p windows/meterpreter/reverse_tcp")),
                    Tool("maltego", listOf("\$ maltego")),
                    Tool("masscan", listOf("\$ masscan -p80,443 10.0.0.0/8")),
                ),
            ),
            ToolSectionModel(
                'N',
                listOf(
                    Tool("nmap", listOf("\$ nmap -sS -A target.com", "\$ nmap -p- 192.168.1.1")),
                    Tool("netcat", listOf("\$ nc -lvp 4444", "\$ nc target.com 22")),
                    Tool("nikto", listOf("\$ nikto -h http://target.com")),
                ),
            ),
            ToolSectionModel(
                'S',
                listOf(
                    Tool("sqlmap", listOf("\$ sqlmap -u 'http://target.com?id=1'", "\$ sqlmap --dbs -u 'url'")),
                    Tool("sublist3r", listOf("\$ sublist3r -d target.com")),
                    Tool("stegcracker", listOf("\$ stegcracker file.jpg wordlist.txt")),
                ),
            ),
            ToolSectionModel(
                'W',
                listOf(
                    Tool("wireshark", listOf("\$ wireshark")),
                    Tool("wfuzz", listOf("\$ wfuzz -c -z file,wordlist.txt http://target.com/FUZZ")),
                    Tool("whatweb", listOf("\$ whatweb target.com")),
                ),
            ),
        )
}
