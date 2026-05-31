import Image from "next/image";

const sponsors = [
  { src: "/spon/lactasoy.JPG", alt: "Lactasoy" },
  { src: "/spon/brightHair.png", alt: "Bright Hair" },
  { src: "/spon/kohkae.jpg", alt: "Koh Kae" },
];

export function SponsorSection() {
  return (
    <section className="w-full py-6">
      <div className="flex items-center justify-center gap-12 flex-wrap px-6">
        {sponsors.map((sponsor) => (
          <div key={sponsor.alt} className="relative h-14 w-28 shrink-0">
            <Image
              src={sponsor.src}
              alt={sponsor.alt}
              fill
              className="object-contain"
            />
          </div>
        ))}
      </div>
    </section>
  );
}
