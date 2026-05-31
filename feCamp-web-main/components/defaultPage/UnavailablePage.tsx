export default async function UnavailablePage() {
  return (
    <div className="flex min-h-screen flex-col bg-[url('/landingPage/bgMobile.png')] bg-size-[100%_100%] bg-no-repeat sm:bg-[url('/landingPage/bgDesktop.png')]">
      <main className="flex w-full flex-1 flex-col items-center pt-20 [@media(min-height:700px)]:pt-32">
        <section className="mb-8 w-full">
          <div className="text-brown-A flex flex-col items-center justify-center p-8 text-center">
            <h2 className="font-header mb-4 text-5xl">Temporary Unavailable</h2>
            <p className="text-md font-medium">
              เกิดข้อผิดพลาดกับเซิร์ฟเวอร์ โปรดเข้าใช้งานใหม่ในภายหลัง
            </p>
          </div>
        </section>
      </main>
    </div>
  );
}
