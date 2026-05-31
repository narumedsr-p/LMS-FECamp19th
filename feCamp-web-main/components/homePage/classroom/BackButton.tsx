"use client"

import Image from "next/image"; // 1. import Image เข้ามา
import { useRouter } from "next/navigation";

export default function BackButton() {
    const router = useRouter();
    
    return (
        <button
            onClick={() => router.push("/home")}
            className="relative transition-transform hover:scale-105 active:scale-95 focus:outline-none"
        >
            <Image 
                src="/classPage/backButton.png" 
                alt="Back Button"
                width={50} 
                height={50} 
                className="drop-shadow-md"
                priority 
            />
        </button>
    )
}